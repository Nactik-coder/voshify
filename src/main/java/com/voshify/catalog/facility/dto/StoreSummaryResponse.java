package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.StoreStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record StoreSummaryResponse(
        UUID id,
        String name,
        String city,
        String phoneNumber,
        Double latitude,
        Double longitude,
        StoreStatus status,
        Double distanceKm,
        BigDecimal serviceRadiusKm,
        Integer totalReviews
) {}
