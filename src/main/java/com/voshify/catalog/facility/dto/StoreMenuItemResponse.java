package com.voshify.catalog.facility.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record StoreMenuItemResponse(
        UUID id,
        String serviceName,
        String description,
        BigDecimal pricePerUnit,
        String category,
        String unitType,
        boolean active
) {}
