package com.voshify.catalog.facility.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public class StorePricingRuleDto {

    private UUID id;

    @NotNull(message = "Store ID is required")
    private UUID storeId;

    @NotNull(message = "Service type ID is required")
    private UUID serviceTypeId;

    @DecimalMin(value = "0.00", inclusive = true, message = "Minimum weight must be >= 0")
    private BigDecimal minWeight;

    @DecimalMin(value = "0.00", inclusive = true, message = "Maximum weight must be >= 0")
    private BigDecimal maxWeight;

    @DecimalMin(value = "0.00", inclusive = true, message = "Price per basket must be >= 0")
    private BigDecimal pricePerBasket;

    @DecimalMin(value = "0.00", inclusive = true, message = "Price per unit must be >= 0")
    private BigDecimal pricePerUnit;

    private boolean express = false;
    private OffsetDateTime validFrom;
    private OffsetDateTime validTo;
    private boolean active = true;

    @AssertTrue(message = "Either pricePerBasket or pricePerUnit must be provided")
    public boolean isPricingConfigured() {
        return pricePerBasket != null || pricePerUnit != null;
    }

    @AssertTrue(message = "Maximum weight must be greater than or equal to minimum weight")
    public boolean isValidWeightRange() {
        if (minWeight == null || maxWeight == null) {
            return true;
        }
        return minWeight.compareTo(maxWeight) <= 0;
    }

    @AssertTrue(message = "validTo must be after or equal to validFrom")
    public boolean isValidDateRange() {
        if (validFrom == null || validTo == null) {
            return true;
        }
        return !validTo.isBefore(validFrom);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getStoreId() {
        return storeId;
    }

    public void setStoreId(UUID storeId) {
        this.storeId = storeId;
    }

    public UUID getServiceTypeId() {
        return serviceTypeId;
    }

    public void setServiceTypeId(UUID serviceTypeId) {
        this.serviceTypeId = serviceTypeId;
    }

    public BigDecimal getMinWeight() {
        return minWeight;
    }

    public void setMinWeight(BigDecimal minWeight) {
        this.minWeight = minWeight;
    }

    public BigDecimal getMaxWeight() {
        return maxWeight;
    }

    public void setMaxWeight(BigDecimal maxWeight) {
        this.maxWeight = maxWeight;
    }

    public BigDecimal getPricePerBasket() {
        return pricePerBasket;
    }

    public void setPricePerBasket(BigDecimal pricePerBasket) {
        this.pricePerBasket = pricePerBasket;
    }

    public BigDecimal getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(BigDecimal pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public boolean isExpress() {
        return express;
    }

    public void setExpress(boolean express) {
        this.express = express;
    }

    public OffsetDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(OffsetDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public OffsetDateTime getValidTo() {
        return validTo;
    }

    public void setValidTo(OffsetDateTime validTo) {
        this.validTo = validTo;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
