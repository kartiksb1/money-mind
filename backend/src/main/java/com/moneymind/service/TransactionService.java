package com.moneymind.service;

import com.moneymind.dto.TransactionDto;
import com.moneymind.entity.*;
import com.moneymind.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final MerchantRepository merchantRepository;
    private final PaymentAppRepository paymentAppRepository;
    private final CashbackStatRepository cashbackStatRepository;

    @Transactional
    public TransactionDto createTransaction(TransactionDto dto, User user) {
        Transaction transaction = Transaction.builder()
                .user(user)
                .amount(dto.getAmount())
                .status(dto.getStatus() != null ? dto.getStatus() : "COMPLETED")
                .expectedCashback(dto.getExpectedCashback() != null ? dto.getExpectedCashback() : BigDecimal.ZERO)
                .actualCashback(dto.getActualCashback() != null ? dto.getActualCashback() : BigDecimal.ZERO)
                .category(dto.getCategory())
                .reason(dto.getReason() != null ? dto.getReason() : "Pending")
                .notes(dto.getNotes())
                .tags(dto.getTags())
                .location(dto.getLocation())
                .upiId(dto.getUpiId())
                .paymentReference(dto.getPaymentReference())
                .build();

        // Link merchant
        if (dto.getMerchantId() != null) {
            Merchant merchant = merchantRepository.findById(dto.getMerchantId()).orElse(null);
            if (merchant != null) {
                transaction.setMerchant(merchant);
                updateMerchantStats(merchant, dto.getAmount());
            }
        }

        // Link payment app
        if (dto.getPaymentAppId() != null) {
            PaymentApp app = paymentAppRepository.findById(dto.getPaymentAppId()).orElse(null);
            if (app != null) {
                transaction.setPaymentApp(app);
                updateAppStats(app, dto.getActualCashback());
            }
        }

        transaction = transactionRepository.save(transaction);

        // Update cashback stats
        if (dto.getPaymentAppId() != null && dto.getActualCashback() != null) {
            updateCashbackStats(user, dto.getPaymentAppId(), dto.getActualCashback());
        }

        return mapToDto(transaction);
    }

    public Page<TransactionDto> getTransactions(Long userId, String category, Pageable pageable) {
        Page<Transaction> transactions;
        if (category != null && !category.isEmpty()) {
            transactions = transactionRepository.findByUserIdAndCategory(userId, category, pageable);
        } else {
            transactions = transactionRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable);
        }
        return transactions.map(this::mapToDto);
    }

    public TransactionDto getTransaction(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        return mapToDto(transaction);
    }

    @Transactional
    public TransactionDto updateTransaction(Long id, TransactionDto dto) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (dto.getAmount() != null) transaction.setAmount(dto.getAmount());
        if (dto.getCategory() != null) transaction.setCategory(dto.getCategory());
        if (dto.getReason() != null) transaction.setReason(dto.getReason());
        if (dto.getNotes() != null) transaction.setNotes(dto.getNotes());
        if (dto.getTags() != null) transaction.setTags(dto.getTags());
        if (dto.getActualCashback() != null) transaction.setActualCashback(dto.getActualCashback());
        if (dto.getStatus() != null) transaction.setStatus(dto.getStatus());

        transaction = transactionRepository.save(transaction);
        return mapToDto(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public List<TransactionDto> getPendingReasons(Long userId) {
        return transactionRepository.findPendingReasons(userId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TransactionDto updateReason(Long id, String reason) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transaction.setReason(reason);
        transaction = transactionRepository.save(transaction);
        return mapToDto(transaction);
    }

    public Page<TransactionDto> search(Long userId, String query, Pageable pageable) {
        return transactionRepository.search(userId, query, pageable).map(this::mapToDto);
    }

    private void updateMerchantStats(Merchant merchant, BigDecimal amount) {
        merchant.setTotalVisits(merchant.getTotalVisits() + 1);
        merchant.setTotalSpend(merchant.getTotalSpend().add(amount));
        merchant.setAvgSpend(merchant.getTotalSpend()
                .divide(BigDecimal.valueOf(merchant.getTotalVisits()), 2, RoundingMode.HALF_UP));
        merchant.setLastVisit(LocalDateTime.now());
        merchantRepository.save(merchant);
    }

    private void updateAppStats(PaymentApp app, BigDecimal cashback) {
        app.setTotalTransactions(app.getTotalTransactions() + 1);
        if (cashback != null && cashback.compareTo(BigDecimal.ZERO) > 0) {
            app.setTotalCashback(app.getTotalCashback().add(cashback));
            app.setAvgCashback(app.getTotalCashback()
                    .divide(BigDecimal.valueOf(app.getTotalTransactions()), 2, RoundingMode.HALF_UP));
            if (cashback.compareTo(app.getHighestCashback()) > 0) {
                app.setHighestCashback(cashback);
            }
            if (app.getLowestCashback().compareTo(BigDecimal.ZERO) == 0
                    || cashback.compareTo(app.getLowestCashback()) < 0) {
                app.setLowestCashback(cashback);
            }
        }
        paymentAppRepository.save(app);
    }

    private void updateCashbackStats(User user, Long appId, BigDecimal cashback) {
        LocalDateTime now = LocalDateTime.now();
        CashbackStat stat = cashbackStatRepository
                .findByUserIdAndAppIdAndMonthAndYear(user.getId(), appId, now.getMonthValue(), now.getYear())
                .orElseGet(() -> {
                    PaymentApp app = paymentAppRepository.findById(appId).orElse(null);
                    return CashbackStat.builder()
                            .user(user)
                            .app(app)
                            .month(now.getMonthValue())
                            .year(now.getYear())
                            .build();
                });

        stat.setTotalCashback(stat.getTotalCashback().add(cashback));
        stat.setTotalTransactions(stat.getTotalTransactions() + 1);
        stat.setAvgCashback(stat.getTotalCashback()
                .divide(BigDecimal.valueOf(stat.getTotalTransactions()), 2, RoundingMode.HALF_UP));
        cashbackStatRepository.save(stat);
    }

    private TransactionDto mapToDto(Transaction t) {
        return TransactionDto.builder()
                .id(t.getId())
                .merchantId(t.getMerchant() != null ? t.getMerchant().getId() : null)
                .merchantName(t.getMerchant() != null ? t.getMerchant().getName() : null)
                .paymentAppId(t.getPaymentApp() != null ? t.getPaymentApp().getId() : null)
                .paymentAppName(t.getPaymentApp() != null ? t.getPaymentApp().getName() : null)
                .amount(t.getAmount())
                .status(t.getStatus())
                .expectedCashback(t.getExpectedCashback())
                .actualCashback(t.getActualCashback())
                .category(t.getCategory())
                .reason(t.getReason())
                .notes(t.getNotes())
                .tags(t.getTags())
                .location(t.getLocation())
                .screenshotUrl(t.getScreenshotUrl())
                .paymentReference(t.getPaymentReference())
                .upiId(t.getUpiId())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}
