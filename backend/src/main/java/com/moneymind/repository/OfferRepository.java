package com.moneymind.repository;

import com.moneymind.entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {

    List<Offer> findByStatusAndExpiryDateAfter(String status, LocalDateTime now);

    @Query("SELECT o FROM Offer o WHERE o.status = 'ACTIVE' AND o.expiryDate > :now " +
           "AND o.app.id = :appId AND o.minAmount <= :amount AND o.maxAmount >= :amount")
    List<Offer> findActiveOffersForApp(@Param("appId") Long appId,
                                       @Param("amount") BigDecimal amount,
                                       @Param("now") LocalDateTime now);

    @Query("SELECT o FROM Offer o WHERE o.status = 'ACTIVE' AND o.expiryDate > :now " +
           "AND o.merchant.id = :merchantId")
    List<Offer> findActiveOffersForMerchant(@Param("merchantId") Long merchantId,
                                            @Param("now") LocalDateTime now);

    @Query("SELECT o FROM Offer o WHERE o.status = 'ACTIVE' AND o.expiryDate > :now " +
           "AND o.category = :category")
    List<Offer> findActiveOffersForCategory(@Param("category") String category,
                                            @Param("now") LocalDateTime now);

    List<Offer> findByAppId(Long appId);
}
