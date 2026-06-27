package com.moneymind.controller;

import com.moneymind.entity.PaymentApp;
import com.moneymind.repository.PaymentAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/payment-apps")
@RequiredArgsConstructor
public class PaymentAppController {

    private final PaymentAppRepository paymentAppRepository;

    @GetMapping
    public ResponseEntity<List<PaymentApp>> getAllApps() {
        return ResponseEntity.ok(paymentAppRepository.findAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<PaymentApp>> getActiveApps() {
        return ResponseEntity.ok(paymentAppRepository.findByIsActiveTrue());
    }

    @GetMapping("/installed")
    public ResponseEntity<List<PaymentApp>> getInstalledApps() {
        return ResponseEntity.ok(paymentAppRepository.findByIsInstalledTrue());
    }

    @PostMapping
    public ResponseEntity<PaymentApp> createApp(@RequestBody PaymentApp app) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentAppRepository.save(app));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentApp> updateApp(@PathVariable Long id, @RequestBody PaymentApp app) {
        PaymentApp existing = paymentAppRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found"));
        existing.setName(app.getName());
        existing.setPackageName(app.getPackageName());
        existing.setIconUrl(app.getIconUrl());
        existing.setDeeplinkScheme(app.getDeeplinkScheme());
        existing.setIsActive(app.getIsActive());
        return ResponseEntity.ok(paymentAppRepository.save(existing));
    }

    @PatchMapping("/{id}/installed")
    public ResponseEntity<PaymentApp> toggleInstalled(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        PaymentApp app = paymentAppRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found"));
        app.setIsInstalled(body.getOrDefault("installed", false));
        return ResponseEntity.ok(paymentAppRepository.save(app));
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<PaymentApp> getAppStats(@PathVariable Long id) {
        return ResponseEntity.ok(paymentAppRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found")));
    }
}
