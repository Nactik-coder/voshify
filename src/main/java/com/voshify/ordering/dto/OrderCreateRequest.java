package com.voshify.ordering.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class OrderCreateRequest {

    private Long id;

    @NotNull(message = "Store ID is required")
    @Positive(message = "Store ID must be a positive number")
    private Long storeId;

    private LocalDateTime orderTime;

    @NotBlank(message = "Pickup address is required")
    @Size(
            min = 5,
            max = 500,
            message = "Pickup address must be between 5 and 500 characters"
    )
    private String pickupAddress;


    @NotBlank(message = "Delivery address is required")
    @Size(
            min = 5,
            max = 500,
            message = "Delivery address must be between 5 and 500 characters"
    )
    private String deliveryAddress;


    @Size(
            max = 1000,
            message = "Notes cannot exceed 1000 characters"
    )
    private String notes;
}