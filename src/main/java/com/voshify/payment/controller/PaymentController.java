package com.voshify.payment.controller;

import com.voshify.payment.database.posgress.entity.Payment;
import com.voshify.payment.dto.PaymentDto;
import com.voshify.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<PaymentDto> getAllPayments() {
        return paymentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentDto> getPaymentById(@PathVariable Long id) {
        return paymentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PaymentDto> createPayment(@Valid @RequestBody PaymentDto payment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.save(payment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentDto> updatePayment(@PathVariable Long id, @Valid @RequestBody PaymentDto paymentDetails) {
        return paymentService.findById(id)
                .map(existingPayment -> {
                    existingPayment.setOrderId(paymentDetails.getOrderId());
                    existingPayment.setOrderCount(paymentDetails.getOrderCount());
                    existingPayment.setAmount(paymentDetails.getAmount());
                    existingPayment.setMethod(paymentDetails.getMethod());
                    existingPayment.setStatus(paymentDetails.getStatus());
                    existingPayment.setTransactionId(paymentDetails.getTransactionId());
                    existingPayment.setPaidAt(paymentDetails.getPaidAt());
                    return ResponseEntity.ok(paymentService.save(existingPayment));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        if (!paymentService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        paymentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
