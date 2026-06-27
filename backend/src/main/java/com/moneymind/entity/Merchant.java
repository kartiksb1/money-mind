package com.moneymind.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "merchants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String upiId;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(length = 100)
    private String category;

    @Builder.Default
    private Integer totalVisits = 0;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal totalSpend = BigDecimal.ZERO;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal avgSpend = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "preferred_app_id")
    private PaymentApp preferredApp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recommended_app_id")
    private PaymentApp recommendedApp;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal cashbackEarned = BigDecimal.ZERO;

    private LocalDateTime lastVisit;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
