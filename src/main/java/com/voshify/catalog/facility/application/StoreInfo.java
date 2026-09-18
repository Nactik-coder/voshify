package com.voshify.catalog.facility.application;

import com.voshify.catalog.facility.database.posgress.entity.enums.StoreStatus;

public record StoreInfo(
        Long id,
        String name,
        String address,
        String city,
        String phoneNumber,
        Float latitude,
        Float longitude,
        StoreStatus status
) {
}
