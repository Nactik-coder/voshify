package com.voshify.identity.user.dto;

import java.util.UUID;
import com.voshify.shared.web.annotation.Pincode;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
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
public class UserAddressDto {

    private UUID id;

    @NotBlank(message = "Address label is required")
    @Size(min = 2, max = 30, message = "Address label must be between 2 and 30 characters")
    @Pattern(
            regexp = "^(HOME|WORK|OTHER)$",
            message = "Address label must be HOME, WORK or OTHER"
    )
    private String label;

    @NotBlank(message = "Address line 1 is required")
    @Size(min = 5, max = 150, message = "Address line 1 must be between 5 and 150 characters")
    private String addressLine1;

    @Size(max = 150, message = "Address line 2 cannot exceed 150 characters")
    private String addressLine2;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "City can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 100, message = "State must be between 2 and 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "State can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String state;

    @NotBlank(message = "Pincode is required")
    @Pincode
    private String pincode;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 100, message = "Country must be between 2 and 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "Country can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String country;

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    private Double longitude;

    @NotNull(message = "Default flag is required")
    private Boolean isDefault;

    @AssertTrue(message = "Address coordinates are not valid")
    public boolean isCoordinatePairValid() {
        if (latitude == null || longitude == null) {
            return true;
        }
        return !(latitude == 0.0 && longitude == 0.0);
    }
}
