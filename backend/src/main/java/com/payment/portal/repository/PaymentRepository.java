package com.payment.portal.repository;

import com.payment.portal.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {
    List<Payment> findByUserId(String userId);
    List<Payment> findByStatus(Payment.Status status);
    List<Payment> findAllByOrderByCreatedAtDesc();
}
