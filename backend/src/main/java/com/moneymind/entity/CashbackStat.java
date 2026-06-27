package com.moneymind.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cashback_stats", indexes = {
    @Index(name = "idx_cashback_stats_app_month", columnList = "app_id,month,year")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashbackStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_id")
    private PaymentApp app;

    private Integer month;
    private Integer year;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal totalCashback = BigDecimal.ZERO;

    @Builder.Default
    private Integer totalTransactions = 0;

    @Column(precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal avgCashback = BigDecimal.ZERO;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
