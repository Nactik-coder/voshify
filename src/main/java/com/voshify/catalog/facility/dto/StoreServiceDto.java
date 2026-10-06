package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceCategory;
import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceUnitType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public class StoreServiceDto {

    private UUID id;

    @NotBlank(message = "Service name is required")
    @Size(min = 2, max = 100, message = "Service name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Service description is required")
    @Size(min = 10, max = 500, message = "Description must be between 10 and 500 characters")
    private String description;

    @NotNull(message = "Price per unit is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @DecimalMax(value = "100000.00", message = "Price cannot exceed 100000")
    @Digits(integer = 8, fraction = 2, message = "Price can have maximum 8 integer digits and 2 decimal places")
    private BigDecimal pricePerUnit;

    @NotNull(message = "Service unit type is required")
    private ServiceUnitType unitType;

    @NotNull(message = "Service category is required")
    private ServiceCategory category;

    private boolean active = true;

    private UUID storeId;
    private UUID serviceTypeId;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(BigDecimal pricePerUnit) { this.pricePerUnit = pricePerUnit; }

    public ServiceUnitType getUnitType() { return unitType; }
    public void setUnitType(ServiceUnitType unitType) { this.unitType = unitType; }

    public ServiceCategory getCategory() { return category; }
    public void setCategory(ServiceCategory category) { this.category = category; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public UUID getStoreId() { return storeId; }
    public void setStoreId(UUID storeId) { this.storeId = storeId; }

    public UUID getServiceTypeId() { return serviceTypeId; }
    public void setServiceTypeId(UUID serviceTypeId) { this.serviceTypeId = serviceTypeId; }
}
