package com.tuvrenbank.customer.entity;

import com.tuvrenbank.customer.enums.CustomerStatus;
import com.tuvrenbank.customer.enums.CustomerType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "customer_info", schema = "customers")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "customer_id")
    private UUID customerId;

    @Column(
            name = "customer_number",
            nullable = false,
            unique = true,
            updatable = false,
            length = 20
    )
    private String customerNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type", nullable = false)
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_status", nullable = false)
    private CustomerStatus customerStatus;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "national_id", unique = true, length = 11)
    private String nationalId;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "company_name", length = 150)
    private String companyName;

    @Column(name = "tax_number", unique = true, length = 10)
    private String taxNumber;

    @Column(
            name = "email",
            nullable = false,
            unique = true,
            length = 150
    )
    private String email;

    @Column(name = "phone_number", nullable = false, length = 16)
    private String phoneNumber;

    @Column(name = "country", nullable = false, length = 100)
    private String country;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "district", nullable = false, length = 100)
    private String district;

    @Column(name = "address", nullable = false, length = 500)
    private String address;

    @CreationTimestamp
    @Column(name = "created_date", updatable = false)
    private Instant createdDate;

    @UpdateTimestamp
    @Column(name = "updated_date")
    private Instant updatedDate;

    @Version
    @Column(name = "version")
    private Long version;

    private Customer(Builder builder) {

        this.customerNumber = builder.customerNumber;
        this.customerType = builder.customerType;
        this.customerStatus = CustomerStatus.PENDING_APPROVAL;

        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.nationalId = builder.nationalId;
        this.birthDate = builder.birthDate;

        this.companyName = builder.companyName;
        this.taxNumber = builder.taxNumber;

        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;

        this.country = builder.country;
        this.city = builder.city;
        this.district = builder.district;
        this.address = builder.address;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String customerNumber;
        private CustomerType customerType;
        private String firstName;
        private String lastName;
        private String nationalId;
        private LocalDate birthDate;
        private String companyName;
        private String taxNumber;
        private String email;
        private String phoneNumber;
        private String country;
        private String city;
        private String district;
        private String address;

        private Builder() {
        }

        public Builder customerNumber(String customerNumber) {
            this.customerNumber = customerNumber;
            return this;
        }

        public Builder customerType(CustomerType customerType) {
            this.customerType = customerType;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder nationalId(String nationalId) {
            this.nationalId = nationalId;
            return this;
        }

        public Builder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public Builder companyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        public Builder taxNumber(String taxNumber) {
            this.taxNumber = taxNumber;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder country(String country) {
            this.country = country;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder district(String district) {
            this.district = district;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Customer build() {

            if (customerNumber == null || customerNumber.isBlank()) {
                throw new IllegalStateException(
                        "Customer number is required"
                );
            }

            if (customerType == null) {
                throw new IllegalStateException(
                        "Customer type is required"
                );
            }

            return new Customer(this);
        }
    }
    public void updateContactInformation(
            String email,
            String phoneNumber,
            String country,
            String city,
            String district,
            String address) {

        this.email = email;
        this.phoneNumber = phoneNumber;
        this.country = country;
        this.city = city;
        this.district = district;
        this.address = address;
    }
}