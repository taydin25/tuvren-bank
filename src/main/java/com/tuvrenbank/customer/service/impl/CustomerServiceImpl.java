package com.tuvrenbank.customer.service.impl;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.dto.request.UpdateCustomerRequest;
import com.tuvrenbank.customer.dto.response.CustomerResponse;
import com.tuvrenbank.customer.entity.Customer;
import com.tuvrenbank.customer.exception.CustomerNotFoundException;
import com.tuvrenbank.customer.generator.CustomerNumberGenerator;
import com.tuvrenbank.customer.mapper.CustomerMapper;
import com.tuvrenbank.customer.repository.CustomerRepository;
import com.tuvrenbank.customer.service.CustomerService;
import com.tuvrenbank.customer.validation.CustomerValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final CustomerValidator customerValidator;
    private final CustomerNumberGenerator customerNumberGenerator;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        customerValidator.validate(request);
        String customerNumber = customerNumberGenerator.generate();
        Customer customer = customerMapper.toEntity(request, customerNumber);
        Customer savedCustomer = customerRepository.save(customer);
        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        return  customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable).map(customerMapper::toResponse);
    }

    @Override
    @Transactional
    public CustomerResponse updateCustomer(UUID id, UpdateCustomerRequest request) {
        Customer customer = findCustomerById(id);
        customerValidator.validateUpdate(customer, request);
        customerMapper.updateEntity(customer, request);
        customerRepository.flush();
        return customerMapper.toResponse(customer);
    }

    private Customer findCustomerById(UUID id) {
        return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }


}