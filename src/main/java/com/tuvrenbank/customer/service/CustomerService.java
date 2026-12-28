package com.tuvrenbank.customer.service;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.dto.request.UpdateCustomerRequest;
import com.tuvrenbank.customer.dto.response.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CustomerService {

    CustomerResponse createCustomer(CreateCustomerRequest request);
    CustomerResponse getCustomerById(UUID id);
    Page<CustomerResponse> getAllCustomers(Pageable pageable);
    CustomerResponse updateCustomer(UUID id, UpdateCustomerRequest request);
}