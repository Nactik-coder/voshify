package com.voshify.catalog.facility.controller;

import com.voshify.catalog.facility.database.posgress.entity.Store;
import com.voshify.catalog.facility.dto.StoreDto;
import com.voshify.catalog.facility.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stores")
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping
    public List<StoreDto> getAllStores() {
        return storeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDto> getStoreById(@PathVariable Long id) {
        return storeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StoreDto> createStore(@Valid @RequestBody StoreDto store) {
        return ResponseEntity.status(HttpStatus.CREATED).body(storeService.save(store));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDto> updateStore(@PathVariable Long id, @Valid @RequestBody StoreDto storeDetails) {
        return storeService.findById(id)
                .map(existingStore -> {
                    existingStore.setName(storeDetails.getName());
                    existingStore.setAddress(storeDetails.getAddress());
                    existingStore.setCity(storeDetails.getCity());
                    existingStore.setPhoneNumber(storeDetails.getPhoneNumber());
                    existingStore.setLatitude(storeDetails.getLatitude());
                    existingStore.setLongitude(storeDetails.getLongitude());
                    existingStore.setStatus(storeDetails.getStatus());
                    return ResponseEntity.ok(storeService.save(existingStore));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable Long id) {
        if (!storeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        storeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
