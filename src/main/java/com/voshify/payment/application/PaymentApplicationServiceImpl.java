package com.voshify.payment.application;

import com.voshify.payment.database.posgress.entity.Payment;
import com.voshify.payment.database.posgress.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentApplicationServiceImpl implements PaymentApplicationService {
    private final PaymentRepository paymentRepository;

    @Override
    public PaymentInfo getPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + paymentId));

        return new PaymentInfo(
                payment.getId(),
                payment.getOrderId(),
                payment.getOrderCount(),
                payment.getAmount(),
                payment.getMethod(),
                payment.getStatus(),
                payment.getTransactionId(),
                payment.getPaidAt()
        );
    }
}
