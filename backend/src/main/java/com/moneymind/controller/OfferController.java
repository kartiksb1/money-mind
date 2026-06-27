package com.moneymind.controller;

import com.moneymind.entity.Offer;
import com.moneymind.repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferRepository offerRepository;

    @GetMapping
    public ResponseEntity<List<Offer>> getAllOffers() {
        return ResponseEntity.ok(offerRepository.findAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Offer>> getActiveOffers() {
        return ResponseEntity.ok(offerRepository.findByStatusAndExpiryDateAfter("ACTIVE", LocalDateTime.now()));
    }

    @PostMapping
    public ResponseEntity<Offer> createOffer(@RequestBody Offer offer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(offerRepository.save(offer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Offer> updateOffer(@PathVariable Long id, @RequestBody Offer offer) {
        Offer existing = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));
        existing.setName(offer.getName());
        existing.setCategory(offer.getCategory());
        existing.setMinAmount(offer.getMinAmount());
        existing.setMaxAmount(offer.getMaxAmount());
        existing.setCashbackAmount(offer.getCashbackAmount());
        existing.setCashbackPercentage(offer.getCashbackPercentage());
        existing.setRewardType(offer.getRewardType());
        existing.setExpiryDate(offer.getExpiryDate());
        existing.setConditions(offer.getConditions());
        existing.setPriority(offer.getPriority());
        existing.setConfidence(offer.getConfidence());
        existing.setSource(offer.getSource());
        return ResponseEntity.ok(offerRepository.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOffer(@PathVariable Long id) {
        offerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Offer> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));
        offer.setStatus(body.get("status"));
        return ResponseEntity.ok(offerRepository.save(offer));
    }
}
