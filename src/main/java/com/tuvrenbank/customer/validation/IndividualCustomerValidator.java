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
public class IndividualCustomerValidator implements CustomerValidationStrategy {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerType getType() {
        return CustomerType.INDIVIDUAL;
    }

    @Override
    public void validate(CreateCustomerRequest request) {

        if (!StringUtils.hasText(request.firstName()) || !StringUtils.hasText(request.lastName())
                || !StringUtils.hasText(request.nationalId()) || request.birthDate() == null) {

            throw new InvalidCustomerException(
                    "Individual customer information is incomplete"
            );
        }

        if (request.companyName() != null
                || request.taxNumber() != null) {

            throw new InvalidCustomerException(
                    "Corporate fields are not allowed"
            );
        }

        if (customerRepository.existsByNationalId(
                request.nationalId())) {

            throw new CustomerAlreadyExistsException(
                    "National ID already exists"
            );
        }
    }
}