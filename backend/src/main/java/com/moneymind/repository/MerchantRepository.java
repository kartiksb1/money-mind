package com.moneymind.repository;

import com.moneymind.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    Optional<Merchant> findByUpiId(String upiId);
    Optional<Merchant> findByNameIgnoreCase(String name);
    List<Merchant> findByCategory(String category);

    @Query("SELECT m FROM Merchant m ORDER BY m.totalVisits DESC")
    List<Merchant> findTopMerchants();

    @Query("SELECT m FROM Merchant m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Merchant> searchByName(String query);
}
