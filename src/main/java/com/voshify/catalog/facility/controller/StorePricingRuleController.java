package com.voshify.catalog.facility.controller;

import com.voshify.catalog.facility.dto.StorePricingRuleDto;
import com.voshify.catalog.facility.service.StorePricingRuleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping({"/api/stores", "/api/store", "/api/v1/facilities"})
public class StorePricingRuleController {

    private final StorePricingRuleService pricingRuleService;

    public StorePricingRuleController(StorePricingRuleService pricingRuleService) {
        this.pricingRuleService = pricingRuleService;
    }

    @GetMapping("/{storeId}/pricing-rules")
    public List<StorePricingRuleDto> getStorePricingRules(@PathVariable UUID storeId) {
        return pricingRuleService.findByStoreId(storeId);
    }

    @GetMapping("/{storeId}/pricing-rules/{ruleId}")
    public ResponseEntity<StorePricingRuleDto> getStorePricingRule(
            @PathVariable UUID storeId,
            @PathVariable UUID ruleId) {
        return pricingRuleService.findByStoreIdAndRuleId(storeId, ruleId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{storeId}/pricing-rules")
    public ResponseEntity<StorePricingRuleDto> createStorePricingRule(
            @PathVariable UUID storeId,
            @Valid @RequestBody StorePricingRuleDto request) {
        request.setStoreId(storeId);
        StorePricingRuleDto created = pricingRuleService.create(storeId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{storeId}/pricing-rules/{ruleId}")
    public ResponseEntity<StorePricingRuleDto> updateStorePricingRule(
            @PathVariable UUID storeId,
            @PathVariable UUID ruleId,
            @Valid @RequestBody StorePricingRuleDto request) {
        request.setStoreId(storeId);
        try {
            return ResponseEntity.ok(pricingRuleService.update(storeId, ruleId, request));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{storeId}/pricing-rules/{ruleId}")
    public ResponseEntity<Void> deleteStorePricingRule(@PathVariable UUID storeId, @PathVariable UUID ruleId) {
        try {
            pricingRuleService.delete(storeId, ruleId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
