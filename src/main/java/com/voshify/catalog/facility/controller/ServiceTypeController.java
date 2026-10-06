package com.voshify.catalog.facility.controller;

import com.voshify.catalog.facility.dto.ServiceTypeDto;
import com.voshify.catalog.facility.service.ServiceTypeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/service-types")
public class ServiceTypeController {

    private final ServiceTypeService serviceTypeService;

    public ServiceTypeController(ServiceTypeService serviceTypeService) {
        this.serviceTypeService = serviceTypeService;
    }

    @GetMapping
    public List<ServiceTypeDto> getAllServiceTypes() {
        return serviceTypeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceTypeDto> getServiceTypeById(@PathVariable UUID id) {
        return serviceTypeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServiceTypeDto> createServiceType(@Valid @RequestBody ServiceTypeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceTypeService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceTypeDto> updateServiceType(@PathVariable UUID id, @Valid @RequestBody ServiceTypeDto dto) {
        if (!serviceTypeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        dto.setId(id);
        return ResponseEntity.ok(serviceTypeService.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServiceType(@PathVariable UUID id) {
        if (!serviceTypeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        serviceTypeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
