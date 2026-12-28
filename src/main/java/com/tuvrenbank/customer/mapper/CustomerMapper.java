package com.tuvrenbank.customer.mapper;

import com.tuvrenbank.customer.dto.request.CreateCustomerRequest;
import com.tuvrenbank.customer.dto.request.UpdateCustomerRequest;
import com.tuvrenbank.customer.dto.response.CustomerResponse;
import com.tuvrenbank.customer.entity.Customer;
import org.hibernate.sql.Update;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer) {

        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getCustomerNumber(),
                customer.getCustomerType(),
                customer.getCustomerStatus(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getCompanyName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getCountry(),
                customer.getCity(),
                customer.getDistrict(),
                customer.getAddress(),
                customer.getCreatedDate(),
                customer.getUpdatedDate()
        );
    }

    public Customer toEntity(
            CreateCustomerRequest request,
            String customerNumber) {

        return Customer.builder()
                .customerNumber(customerNumber)
                .customerType(request.customerType())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .nationalId(request.nationalId())
                .birthDate(request.birthDate())
                .companyName(request.companyName())
                .taxNumber(request.taxNumber())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .country(request.country())
                .city(request.city())
                .district(request.district())
                .address(request.address())
                .build();
    }

    public void updateEntity(
            Customer customer,
            UpdateCustomerRequest request) {

        customer.updateContactInformation(
                request.email(),
                request.phoneNumber(),
                request.country(),
                request.city(),
                request.district(),
                request.address()
        );
    }
}