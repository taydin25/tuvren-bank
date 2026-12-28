package com.tuvrenbank.customer.repository;

import com.tuvrenbank.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByNationalId(String nationalId);

    boolean existsByTaxNumber(String taxNumber);

    boolean existsByEmail(String email);

    @Query(value = "SELECT nextval('customers.customer_number_seq')", nativeQuery = true)
    Long getNextCustomerNumber();

    boolean existsByEmailAndCustomerIdNot(String email, UUID customerId);

}