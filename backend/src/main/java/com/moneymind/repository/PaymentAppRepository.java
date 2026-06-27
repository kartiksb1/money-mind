package com.moneymind.repository;

import com.moneymind.entity.PaymentApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentAppRepository extends JpaRepository<PaymentApp, Long> {
    Optional<PaymentApp> findByPackageName(String packageName);
    List<PaymentApp> findByIsActiveTrue();
    List<PaymentApp> findByIsInstalledTrue();
    Optional<PaymentApp> findByNameIgnoreCase(String name);
}
