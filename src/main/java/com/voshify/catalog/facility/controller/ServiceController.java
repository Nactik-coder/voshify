package com.voshify.catalog.facility.controller;

import com.voshify.catalog.facility.database.posgress.entity.Services;
import com.voshify.catalog.facility.dto.ServiceDto;
import com.voshify.catalog.facility.service.ServicesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {
    private final ServicesService servicesService;

    public ServiceController(ServicesService servicesService) {
        this.servicesService = servicesService;
    }

    @GetMapping
    public List<ServiceDto> getAllServices() {
        return servicesService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceDto> getServiceById(@PathVariable Long id) {
        return servicesService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServiceDto> createService(@Valid @RequestBody ServiceDto service) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicesService.save(service));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceDto> updateService(@PathVariable Long id, @Valid @RequestBody ServiceDto serviceDetails) {
        return servicesService.findById(id)
                .map(existingService -> {
                    existingService.setName(serviceDetails.getName());
                    existingService.setDescription(serviceDetails.getDescription());
                    existingService.setPricePerUnit(serviceDetails.getPricePerUnit());
                    existingService.setUnitType(serviceDetails.getUnitType());
                    existingService.setCategory(serviceDetails.getCategory());
                    existingService.setActive(serviceDetails.isActive());
                    return ResponseEntity.ok(servicesService.save(existingService));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        if (!servicesService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        servicesService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
