CREATE TABLE IF NOT EXISTS employees (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(80) NOT NULL,
    salary DECIMAL(12,2) NOT NULL,
    manager_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(10) NOT NULL,
    street VARCHAR(120),
    city VARCHAR(80),
    state VARCHAR(80),
    pin_code VARCHAR(6),
    PRIMARY KEY (id)
) ENGINE=InnoDB;
