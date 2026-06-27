package com.moneymind.repository;

import com.moneymind.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Page<Transaction> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    Page<Transaction> findByUserIdAndCategory(Long userId, String category, Pageable pageable);

    List<Transaction> findByUserIdAndReasonIgnoreCase(Long userId, String reason);

    @Query("SELECT t FROM Transaction t WHERE t.user.id = :userId AND t.reason = 'Pending'")
    List<Transaction> findPendingReasons(@Param("userId") Long userId);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user.id = :userId " +
           "AND t.createdAt >= :startDate AND t.createdAt <= :endDate")
    BigDecimal sumAmountByPeriod(@Param("userId") Long userId,
                                 @Param("startDate") LocalDateTime startDate,
                                 @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COALESCE(SUM(t.actualCashback), 0) FROM Transaction t WHERE t.user.id = :userId " +
           "AND t.createdAt >= :startDate AND t.createdAt <= :endDate")
    BigDecimal sumCashbackByPeriod(@Param("userId") Long userId,
                                    @Param("startDate") LocalDateTime startDate,
                                    @Param("endDate") LocalDateTime endDate);

    @Query("SELECT t FROM Transaction t WHERE t.user.id = :userId AND t.createdAt >= :startDate " +
           "ORDER BY t.createdAt DESC")
    List<Transaction> findRecentTransactions(@Param("userId") Long userId,
                                             @Param("startDate") LocalDateTime startDate);

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.user.id = :userId AND t.paymentApp.id = :appId")
    Long countByUserAndApp(@Param("userId") Long userId, @Param("appId") Long appId);

    @Query("SELECT t.category, COUNT(t), SUM(t.amount) FROM Transaction t " +
           "WHERE t.user.id = :userId AND t.createdAt >= :startDate " +
           "GROUP BY t.category ORDER BY SUM(t.amount) DESC")
    List<Object[]> getCategoryDistribution(@Param("userId") Long userId,
                                           @Param("startDate") LocalDateTime startDate);

    @Query("SELECT t FROM Transaction t WHERE t.user.id = :userId " +
           "AND (LOWER(t.merchant.name) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.category) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.reason) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.notes) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Transaction> search(@Param("userId") Long userId, @Param("query") String query, Pageable pageable);
}
