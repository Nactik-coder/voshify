package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.StoreStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record StoreDetailResponse(
        UUID id,
        String name,
        String description,
        String city,
        String phoneNumber,
        Double latitude,
        Double longitude,
        StoreStatus status,
        Integer totalReviews,
        BigDecimal serviceRadiusKm,
        String imageUrl
) {}
