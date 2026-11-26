package com.fooddelivery.backend.payment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fooddelivery.backend.payment.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    List<Payment> findByOrderId(Long orderId);

    Optional<Payment> findByProviderPaymentId(
            String providerPaymentId
    );

    Optional<Payment> findByIdempotencyKey(
            String idempotencyKey
    );
}