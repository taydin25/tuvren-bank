package com.tuvrenbank.customer.validation;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.enums.CustomerType;

public interface CustomerValidationStrategy {

    CustomerType getType();
    void validate(CreateCustomerRequest request);
}