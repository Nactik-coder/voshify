package com.voshify.logistics.application;

import com.voshify.logistics.database.posgress.entity.Rider;
import com.voshify.logistics.database.posgress.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiderApplicationServiceImpl implements RiderApplicationService {
    private final RiderRepository riderRepository;

    @Override
    public RiderInfo getRider(Long riderId) {
        Rider rider = riderRepository.findById(riderId)
                .orElseThrow(() -> new RuntimeException("Rider not found with id: " + riderId));

        return new RiderInfo(
                rider.getId(),
                rider.getName(),
                rider.getPhoneNumber(),
                rider.getVehicleNumber(),
                rider.getVehicleType(),
                rider.getStatus()
        );
    }
}
