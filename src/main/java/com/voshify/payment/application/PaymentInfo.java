package com.voshify.payment.application;

import com.voshify.payment.database.posgress.entity.enums.Method;
import com.voshify.payment.database.posgress.entity.enums.Status;

import java.time.LocalDate;

public record PaymentInfo(
        Long id,
        Long orderId,
        Integer orderCount,
        Float amount,
        Method method,
        Status status,
        String transactionId,
        LocalDate paidAt
) {
}
