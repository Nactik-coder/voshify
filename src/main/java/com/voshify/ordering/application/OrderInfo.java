package com.voshify.ordering.application;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderInfo(
        UUID id,
        UUID userId,
        UUID riderId,
        UUID storeId,
        String orderNumber,
        LocalDateTime orderTime,
        BigDecimal totalAmount,
        String pickupAddress,
        String deliveryAddress,
        String notes
) {
}
