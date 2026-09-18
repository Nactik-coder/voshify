package com.voshify.ordering.application;

import com.voshify.ordering.database.posgress.entity.enums.Rating;

public record ReviewInfo(
        Long id,
        Long orderId,
        Long userId,
        Long storeId,
        Rating rating,
        String comment
) {
}
