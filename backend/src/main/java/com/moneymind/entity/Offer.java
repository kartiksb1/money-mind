package com.moneymind.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "offers", indexes = {
    @Index(name = "idx_offers_app_id", columnList = "app_id"),
    @Index(name = "idx_offers_status", columnList = "status"),
    @Index(name = "idx_offers_expiry", columnList = "expiryDate")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_id")
    private PaymentApp app;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;

    @Column(length = 100)
    private String category;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal minAmount = BigDecimal.ZERO;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal maxAmount = new BigDecimal("999999");

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal cashbackAmount = BigDecimal.ZERO;

    @Column(precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal cashbackPercentage = BigDecimal.ZERO;

    @Column(length = 50)
    private String rewardType; // CASHBACK, COUPON, SCRATCH_CARD, COINS

    private LocalDateTime expiryDate;

    @Column(columnDefinition = "TEXT")
    private String conditions;

    @Builder.Default
    private Integer priority = 0;

    @Column(precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal confidence = new BigDecimal("50");

    @Column(length = 100)
    private String source;

    @Column(length = 20)
    @Builder.Default
    private String status = "ACTIVE";

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
