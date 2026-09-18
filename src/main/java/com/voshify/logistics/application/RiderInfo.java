package com.voshify.logistics.application;

import com.voshify.logistics.database.posgress.entity.enums.RiderStatus;
import com.voshify.logistics.database.posgress.entity.enums.RiderVehicle;

public record RiderInfo(
        Long id,
        String name,
        String phoneNumber,
        String vehicleNumber,
        RiderVehicle vehicleType,
        RiderStatus status
) {
}
