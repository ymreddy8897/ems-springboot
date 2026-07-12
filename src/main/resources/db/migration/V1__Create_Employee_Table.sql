CREATE TABLE employees
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    employee_code VARCHAR(20) NOT NULL UNIQUE,

    first_name VARCHAR(50) NOT NULL,

    last_name VARCHAR(50) NOT NULL,

    email VARCHAR(100) NOT NULL UNIQUE,

    phone VARCHAR(15),

    department VARCHAR(50),

    designation VARCHAR(50),

    salary DECIMAL(12,2),

    joining_date DATE,

    status VARCHAR(20),

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);