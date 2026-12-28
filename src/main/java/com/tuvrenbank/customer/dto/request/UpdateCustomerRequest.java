package com.tuvrenbank.customer.dto.request;

import jakarta.validation.constraints.*;

public record UpdateCustomerRequest(

        @NotBlank
        @Email
        @Size(max = 150)
        String email,

        @NotBlank
        @Pattern(regexp = "^\\+?[0-9]{10,15}$")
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