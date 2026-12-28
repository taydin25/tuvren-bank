package com.tuvrenbank.customer.dto.response;

import com.tuvrenbank.customer.enums.CustomerStatus;
import com.tuvrenbank.customer.enums.CustomerType;
import java.time.Instant;
import java.util.UUID;

public record CustomerResponse(

        UUID customerId,

        String customerNumber,

        CustomerType customerType,

        CustomerStatus customerStatus,

        String firstName,

        String lastName,

        String companyName,

        String email,

        String phoneNumber,

        String country,

        String city,

        String district,

        String address,

        Instant createdDate,

        Instant updatedDate

) {}