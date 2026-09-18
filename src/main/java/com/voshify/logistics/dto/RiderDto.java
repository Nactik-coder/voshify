package com.voshify.logistics.dto;

import com.voshify.logistics.database.posgress.entity.enums.RiderStatus;
import com.voshify.logistics.database.posgress.entity.enums.RiderVehicle;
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
public class RiderDto {

    private Long id;

    @NotBlank(message = "Rider name is required")
    @Size(
            min = 2,
            max = 100,
            message = "Rider name must be between 2 and 100 characters"
    )
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "Rider name can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String name;


    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Phone number must be a valid 10-digit Indian mobile number"
    )
    private String phoneNumber;


    @NotBlank(message = "Vehicle number is required")
    @Size(
            min = 8,
            max = 15,
            message = "Vehicle number must be between 8 and 15 characters"
    )
    @Pattern(
            regexp = "^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{1,4}$",
            message = "Invalid vehicle registration number"
    )
    private String vehicleNumber;


    @NotNull(message = "Vehicle type is required")
    private RiderVehicle vehicleType;


    @NotNull(message = "Rider status is required")
    private RiderStatus status;
}