package com.tuvrenbank.customer.dto.request;

import com.tuvrenbank.customer.enums.CustomerType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateCustomerRequest(

        @NotNull(message = "Customer type is required")
        CustomerType customerType,

        @Size(max = 50)
        String firstName,

        @Size(max = 50)
        String lastName,

        @Pattern(
                regexp = "^[1-9][0-9]{10}$",
                message = "National ID must contain 11 digits"
        )
        String nationalId,

        @Past(message = "Birth date must be in the past")
        LocalDate birthDate,

        @Size(max = 150)
        String companyName,

        @Pattern(
                regexp = "^[0-9]{10}$",
                message = "Tax number must contain 10 digits"
        )
        String taxNumber,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 150)
        String email,

        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^\\+?[0-9]{10,15}$",
                message = "Invalid phone number"
        )
        String phoneNumber,

        @NotBlank
        @Size(max = 100)
        String country,

        @NotBlank
        @Size(max = 100)
        String city,

        @NotBlank
        @Size(max = 100)
        String district,

        @NotBlank
        @Size(max = 500)
        String address

) {}