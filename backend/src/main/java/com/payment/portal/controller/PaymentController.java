package com.payment.portal.controller;

import com.payment.portal.dto.PaymentRequest;
import com.payment.portal.model.Payment;
import com.payment.portal.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        Map<String, Object> response = new HashMap<>();
        response.put("payments", payments);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable String id) {
        Payment payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(@Valid @RequestBody PaymentRequest request) {
        Payment payment = paymentService.createPayment(request);
        return ResponseEntity.ok(payment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable String id, @RequestBody PaymentRequest request) {
        Payment payment = paymentService.updatePayment(id, request);
        return ResponseEntity.ok(payment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePayment(@PathVariable String id) {
        paymentService.deletePayment(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Payment deleted successfully");
        return ResponseEntity.ok(response);
    }
}
