package com.voshify.logistics.controller;

import com.voshify.logistics.database.posgress.entity.Rider;
import com.voshify.logistics.dto.RiderDto;
import com.voshify.logistics.service.RiderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/riders")
public class RiderController {
    private final RiderService riderService;

    public RiderController(RiderService riderService) {
        this.riderService = riderService;
    }

    @GetMapping
    public List<RiderDto> getAllRiders() {
        return riderService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RiderDto> getRiderById(@PathVariable Long id) {
        return riderService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RiderDto> createRider(@Valid @RequestBody RiderDto rider) {
        return ResponseEntity.status(HttpStatus.CREATED).body(riderService.save(rider));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RiderDto> updateRider(@PathVariable Long id, @Valid @RequestBody RiderDto riderDetails) {
        return riderService.findById(id)
                .map(existingRider -> {
                    existingRider.setName(riderDetails.getName());
                    existingRider.setPhoneNumber(riderDetails.getPhoneNumber());
                    existingRider.setVehicleNumber(riderDetails.getVehicleNumber());
                    existingRider.setVehicleType(riderDetails.getVehicleType());
                    existingRider.setStatus(riderDetails.getStatus());
                    return ResponseEntity.ok(riderService.save(existingRider));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRider(@PathVariable Long id) {
        if (!riderService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        riderService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
