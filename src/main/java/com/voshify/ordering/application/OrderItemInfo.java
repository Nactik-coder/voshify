package com.voshify.ordering.application;

import java.util.UUID;

public record OrderItemInfo(
        UUID id,
        UUID orderId,
        UUID serviceId,
        Integer quantity,
        Float price,
        String specialInstructions
) {
}
