package com.voshify.catalog.facility.dto;

import com.voshify.catalog.facility.database.posgress.entity.enums.StoreStatus;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class StoreDto {

    private Long id;


    @NotBlank(message = "Store name is required")
    @Size(
            min = 2,
            max = 150,
            message = "Store name must be between 2 and 150 characters"
    )
    private String name;


    @NotBlank(message = "Store address is required")
    @Size(
            min = 5,
            max = 500,
            message = "Address must be between 5 and 500 characters"
    )
    private String address;


    @NotBlank(message = "City is required")
    @Size(
            min = 2,
            max = 100,
            message = "City must be between 2 and 100 characters"
    )
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "City can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String city;


    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Phone number must be a valid 10-digit Indian mobile number"
    )
    private String phoneNumber;



    @DecimalMin(
            value = "-90.0",
            message = "Latitude must be between -90 and 90"
    )
    @DecimalMax(
            value = "90.0",
            message = "Latitude must be between -90 and 90"
    )
    @Digits(
            integer = 2,
            fraction = 6,
            message = "Latitude can have up to 6 decimal places"
    )
    private Double latitude;



    @DecimalMin(
            value = "-180.0",
            message = "Longitude must be between -180 and 180"
    )
    @DecimalMax(
            value = "180.0",
            message = "Longitude must be between -180 and 180"
    )
    @Digits(
            integer = 3,
            fraction = 6,
            message = "Longitude can have up to 6 decimal places"
    )
    private Double longitude;


    @NotNull(message = "Store status is required")
    private StoreStatus status;
}