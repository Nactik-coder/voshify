package com.voshify.ordering.application;

import java.util.Set;

public record OrderItemInfo(
        Long id,
        Set<Long> orderIds,
        Long serviceId,
        Integer quantity,
        Float price,
        String specialInstructions
) {
}
