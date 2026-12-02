-- Fictional assignment seed records for the PROD environment.
-- Fixed primary keys + INSERT IGNORE prevent duplicate inserts and avoid overwriting
-- existing rows during normal application restarts/deployments.
INSERT IGNORE INTO employees
(id, name, department, salary, manager_name, phone_number, street, city, state, pin_code)
VALUES
(1, 'Aarav Sharma', 'Engineering', 85000.00, 'Priya Reddy', '9876501001', '12 Lake View Road', 'Hyderabad', 'Telangana', '500081'),
(2, 'Diya Patel', 'Human Resources', 62000.00, 'Kiran Rao', '9876501002', '24 Green Park', 'Secunderabad', 'Telangana', '500003'),
(3, 'Rohan Kumar', 'Finance', 71000.00, 'Meera Nair', '9876501003', '8 Market Street', 'Warangal', 'Telangana', '506002'),
(4, 'Ananya Singh', 'Engineering', 92000.00, 'Priya Reddy', '9876501004', '16 Tech Enclave', 'Hyderabad', 'Telangana', '500032'),
(5, 'Vikram Reddy', 'Sales', 58000.00, 'Suresh Menon', '9876501005', '5 Station Road', 'Karimnagar', 'Telangana', '505001'),
(6, 'Ishita Gupta', 'Marketing', 66000.00, 'Meera Nair', '9876501006', '31 Rose Colony', 'Nizamabad', 'Telangana', '503001'),
(7, 'Arjun Rao', 'Operations', 69000.00, 'Kiran Rao', '9876501007', '9 Teachers Colony', 'Khammam', 'Telangana', '507002'),
(8, 'Sana Khan', 'Engineering', 88000.00, 'Priya Reddy', '9876501008', '42 Pearl Avenue', 'Hyderabad', 'Telangana', '500034'),
(9, 'Neel Joshi', 'Support', 49000.00, 'Suresh Menon', '9876501009', '7 Hill Road', 'Adilabad', 'Telangana', '504001'),
(10, 'Kavya Das', 'Finance', 76000.00, 'Meera Nair', '9876501010', '19 Sunrise Layout', 'Siddipet', 'Telangana', '502103');
