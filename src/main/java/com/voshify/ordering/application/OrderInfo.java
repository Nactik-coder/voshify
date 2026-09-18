package com.voshify.ordering.application;

import java.time.LocalDateTime;

public record OrderInfo(
        Long id,
        Long userId,
        Long riderId,
        Long storeId,
        String orderNumber,
        LocalDateTime orderTime,
        Float totalAmount,
        String pickupAddress,
        String deliveryAddress,
        String notes
) {
}
