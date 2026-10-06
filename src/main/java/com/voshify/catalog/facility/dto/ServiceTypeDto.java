package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public class ServiceTypeDto {
    private UUID id;

    @NotBlank(message = "Service type name is required")
    @Size(min = 2, max = 100, message = "Service type name must be between 2 and 100 characters")
    private String name;

    @NotNull(message = "Service category is required")
    private ServiceCategory type;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @DecimalMin(value = "0.00", inclusive = true, message = "Base price must be >= 0")
    private BigDecimal basePrice;

    private boolean active = true;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ServiceCategory getType() { return type; }
    public void setType(ServiceCategory type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
