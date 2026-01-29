package com.payment.portal.service;

import com.payment.portal.dto.PaymentRequest;
import com.payment.portal.model.Payment;
import com.payment.portal.repository.PaymentRepository;
import com.payment.portal.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public List<Payment> getAllPayments() {
        return paymentRepository.findAllByOrderByCreatedAtDesc();
    }

    public Payment getPaymentById(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment createPayment(PaymentRequest request) {
        String userId = getCurrentUserId();

        Payment.Status status = Payment.Status.PENDING;
        if (request.getStatus() != null) {
            try {
                status = Payment.Status.valueOf(request.getStatus());
            } catch (IllegalArgumentException ignored) {
            }
        }

        Payment payment = Payment.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .status(status)
                .recipientName(request.getRecipientName())
                .recipientEmail(request.getRecipientEmail())
                .userId(userId)
                .build();

        return paymentRepository.save(payment);
    }

    public Payment updatePayment(String id, PaymentRequest request) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (request.getDescription() != null) {
            payment.setDescription(request.getDescription());
        }
        if (request.getAmount() != null) {
            payment.setAmount(request.getAmount());
        }
        if (request.getStatus() != null) {
            payment.setStatus(Payment.Status.valueOf(request.getStatus()));
        }
        if (request.getRecipientName() != null) {
            payment.setRecipientName(request.getRecipientName());
        }
        if (request.getRecipientEmail() != null) {
            payment.setRecipientEmail(request.getRecipientEmail());
        }

        return paymentRepository.save(payment);
    }

    public void deletePayment(String id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found");
        }
        paymentRepository.deleteById(id);
    }

    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetails userDetails) {
            return userDetails.getUser().getId();
        }
        return null;
    }
}
