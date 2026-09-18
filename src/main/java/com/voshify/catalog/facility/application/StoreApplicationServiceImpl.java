package com.voshify.catalog.facility.application;

import com.voshify.catalog.facility.database.posgress.entity.Store;
import com.voshify.catalog.facility.database.posgress.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StoreApplicationServiceImpl implements StoreApplicationService {
    private final StoreRepository storeRepository;

    @Override
    public StoreInfo getStore(Long storeId) {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new RuntimeException("Store not found with id: " + storeId));

        return new StoreInfo(
                store.getId(),
                store.getName(),
                store.getAddress(),
                store.getCity(),
                store.getPhoneNumber(),
                store.getLatitude(),
                store.getLongitude(),
                store.getStatus()
        );
    }
}
