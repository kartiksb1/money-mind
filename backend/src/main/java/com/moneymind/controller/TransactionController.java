package com.moneymind.controller;

import com.moneymind.dto.TransactionDto;
import com.moneymind.entity.User;
import com.moneymind.service.AuthService;
import com.moneymind.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final AuthService authService;

    @GetMapping
    public ResponseEntity<Page<TransactionDto>> getTransactions(
            Authentication auth,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String category) {
        User user = authService.getUserByEmail(auth.getName());
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return ResponseEntity.ok(transactionService.getTransactions(user.getId(), category, pageRequest));
    }

    @PostMapping
    public ResponseEntity<TransactionDto> createTransaction(
            Authentication auth,
            @RequestBody TransactionDto dto) {
        User user = authService.getUserByEmail(auth.getName());
        TransactionDto created = transactionService.createTransaction(dto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDto> getTransaction(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransaction(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDto> updateTransaction(
            @PathVariable Long id,
            @RequestBody TransactionDto dto) {
        return ResponseEntity.ok(transactionService.updateTransaction(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pending-reasons")
    public ResponseEntity<List<TransactionDto>> getPendingReasons(Authentication auth) {
        User user = authService.getUserByEmail(auth.getName());
        return ResponseEntity.ok(transactionService.getPendingReasons(user.getId()));
    }

    @PatchMapping("/{id}/reason")
    public ResponseEntity<TransactionDto> updateReason(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(transactionService.updateReason(id, body.get("reason")));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TransactionDto>> search(
            Authentication auth,
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        User user = authService.getUserByEmail(auth.getName());
        PageRequest pageRequest = PageRequest.of(page, size);
        return ResponseEntity.ok(transactionService.search(user.getId(), q, pageRequest));
    }
}
