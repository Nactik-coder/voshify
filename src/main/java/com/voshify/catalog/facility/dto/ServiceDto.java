package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceCategory;
import com.voshify.catalog.facility.database.posgress.entity.enums.ServiceUnitType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ServiceDto {

    private Long id;


    @NotBlank(message = "Service name is required")
    @Size(
            min = 2,
            max = 100,
            message = "Service name must be between 2 and 100 characters"
    )
    private String name;


    @NotBlank(message = "Service description is required")
    @Size(
            min = 10,
            max = 500,
            message = "Description must be between 10 and 500 characters"
    )
    private String description;


    @NotNull(message = "Price per unit is required")
    @DecimalMin(
            value = "0.01",
            message = "Price must be greater than 0"
    )
    @DecimalMax(
            value = "100000.00",
            message = "Price cannot exceed 100000"
    )
    @Digits(
            integer = 8,
            fraction = 2,
            message = "Price can have maximum 8 integer digits and 2 decimal places"
    )
    private BigDecimal pricePerUnit;


    @NotNull(message = "Service unit type is required")
    private ServiceUnitType unitType;


    @NotNull(message = "Service category is required")
    private ServiceCategory category;


    private boolean active;
}