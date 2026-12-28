package com.tuvrenbank.customer.validation;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.dto.request.UpdateCustomerRequest;
import com.tuvrenbank.customer.entity.Customer;
import com.tuvrenbank.customer.enums.CustomerType;
import com.tuvrenbank.customer.exception.CustomerAlreadyExistsException;
import com.tuvrenbank.customer.exception.InvalidCustomerException;
import com.tuvrenbank.customer.repository.CustomerRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CustomerValidator {

    private final CustomerRepository customerRepository;

    private final Map<CustomerType, CustomerValidationStrategy> strategies;

    public CustomerValidator(CustomerRepository customerRepository, List<CustomerValidationStrategy> strategies) {

        this.customerRepository = customerRepository;

        this.strategies = strategies.stream()
                .collect(Collectors.toUnmodifiableMap(
                        CustomerValidationStrategy::getType,
                        Function.identity()
                ));
    }

    public void validate(CreateCustomerRequest request) {

        if (request.customerType() == null) {
            throw new InvalidCustomerException(
                    "Customer type is required"
            );
        }

        CustomerValidationStrategy strategy =
                strategies.get(request.customerType());

        if (strategy == null) {
            throw new InvalidCustomerException(
                    "Unsupported customer type"
            );
        }

        strategy.validate(request);

        validateEmail(request.email());
    }

    private void validateEmail(String email) {

        if (customerRepository.existsByEmail(email)) {
            throw new CustomerAlreadyExistsException(
                    "Email already exists"
            );
        }
    }

    public void validateUpdate(Customer customer, UpdateCustomerRequest request) {

        if (!customer.getEmail().equals(request.email())
                && customerRepository.existsByEmailAndCustomerIdNot(
                request.email(),
                customer.getCustomerId())) {

            throw new CustomerAlreadyExistsException(
                    "Email already exists"
            );
        }
    }
}