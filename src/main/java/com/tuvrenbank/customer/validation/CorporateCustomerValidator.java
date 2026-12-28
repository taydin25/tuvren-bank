package com.tuvrenbank.customer.validation;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.enums.CustomerType;
import com.tuvrenbank.customer.exception.CustomerAlreadyExistsException;
import com.tuvrenbank.customer.exception.InvalidCustomerException;
import com.tuvrenbank.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class CorporateCustomerValidator implements CustomerValidationStrategy {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerType getType() {
        return CustomerType.CORPORATE;
    }

    @Override
    public void validate(CreateCustomerRequest request) {

        if (!StringUtils.hasText(request.companyName())
                || !StringUtils.hasText(request.taxNumber())) {

            throw new InvalidCustomerException(
                    "Corporate customer information is incomplete"
            );
        }

        if (request.firstName() != null
                || request.lastName() != null
                || request.nationalId() != null
                || request.birthDate() != null) {

            throw new InvalidCustomerException(
                    "Individual fields are not allowed"
            );
        }

        if (customerRepository.existsByTaxNumber(
                request.taxNumber())) {

            throw new CustomerAlreadyExistsException(
                    "Tax number already exists"
            );
        }
    }
}