CREATE SCHEMA IF NOT EXISTS customers;

CREATE SEQUENCE customers.customer_number_seq
    START WITH 100000001
    INCREMENT BY 1;

CREATE TABLE customers.customer_info
(
    customer_id UUID PRIMARY KEY,

    customer_number VARCHAR(20) NOT NULL UNIQUE,

    customer_type VARCHAR(255) NOT NULL,

    customer_status VARCHAR(255) NOT NULL
                            DEFAULT 'PENDING_APPROVAL',

    first_name VARCHAR(50),

    last_name VARCHAR(50),

    national_id VARCHAR(11) UNIQUE,

    birth_date DATE,

    company_name VARCHAR(150),

    tax_number VARCHAR(10) UNIQUE,

    email VARCHAR(150) NOT NULL UNIQUE,

    phone_number VARCHAR(16) NOT NULL,

    country VARCHAR(100) NOT NULL,

    city VARCHAR(100) NOT NULL,

    district VARCHAR(100) NOT NULL,

    address VARCHAR(500) NOT NULL,

    created_date TIMESTAMP WITH TIME ZONE
        NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_date TIMESTAMP WITH TIME ZONE
        NOT NULL DEFAULT CURRENT_TIMESTAMP,

    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT chk_customer_type
        CHECK (
            customer_type IN (
                              'INDIVIDUAL',
                              'CORPORATE'
                )
            ),

    CONSTRAINT chk_customer_status
        CHECK (
            customer_status IN (
                                'PENDING_APPROVAL',
                                'ACTIVE',
                                'INACTIVE',
                                'BLOCKED',
                                'SUSPENDED',
                                'CLOSED'
                )
            ),

    CONSTRAINT chk_customer_required_fields
        CHECK (
            (
                customer_type = 'INDIVIDUAL'
                    AND first_name IS NOT NULL
                    AND last_name IS NOT NULL
                    AND national_id IS NOT NULL
                    AND birth_date IS NOT NULL
                )
                OR
            (
                customer_type = 'CORPORATE'
                    AND company_name IS NOT NULL
                    AND tax_number IS NOT NULL
                )
            )
);