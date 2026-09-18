package com.voshify.identity.user.dto;

import com.voshify.shared.web.annotation.Adult;
import com.voshify.shared.web.annotation.Contact;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserDto {

    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z\\s.'-]+$",
            message = "Name can contain only letters, spaces, dots, apostrophes and hyphens"
    )
    private String name;


    @NotBlank(message = "Phone number is required")
    @Contact
    private String phone;


    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;


    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 500, message = "Address must be between 5 and 500 characters")
    private String address;


    @NotBlank(message = "Gender is required")
    @Pattern(
            regexp = "^(MALE|FEMALE|OTHER)$",
            message = "Gender must be MALE, FEMALE or OTHER"
    )
    private String gender;


    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @Adult
    private LocalDate dateOfBirth;
}
