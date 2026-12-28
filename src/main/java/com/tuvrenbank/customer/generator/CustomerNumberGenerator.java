package com.tuvrenbank.customer.generator;

import com.tuvrenbank.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerNumberGenerator {

    private final CustomerRepository customerRepository;

    public String generate() {

        return customerRepository.getNextCustomerNumber().toString();
    }
}