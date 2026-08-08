CREATE TABLE customers
(
    id BIGSERIAL PRIMARY KEY,

    customer_name VARCHAR(150) NOT NULL,

    email VARCHAR(255),

    phone VARCHAR(20),

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_by VARCHAR(100),

    created_date TIMESTAMP,

    updated_by VARCHAR(100),

    updated_date TIMESTAMP
);