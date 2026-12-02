package com.example.employeemanagement.config;

import com.example.employeemanagement.model.Address;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    @Profile("dev")
    CommandLineRunner seedDevEmployees(EmployeeRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.saveAll(List.of(
                new Employee("Aarav Sharma", "Engineering", new BigDecimal("85000.00"), "Priya Reddy", "9876501001", new Address("12 Lake View Road", "Hyderabad", "Telangana", "500081")),
                new Employee("Diya Patel", "Human Resources", new BigDecimal("62000.00"), "Kiran Rao", "9876501002", new Address("24 Green Park", "Secunderabad", "Telangana", "500003")),
                new Employee("Rohan Kumar", "Finance", new BigDecimal("71000.00"), "Meera Nair", "9876501003", new Address("8 Market Street", "Warangal", "Telangana", "506002")),
                new Employee("Ananya Singh", "Engineering", new BigDecimal("92000.00"), "Priya Reddy", "9876501004", new Address("16 Tech Enclave", "Hyderabad", "Telangana", "500032")),
                new Employee("Vikram Reddy", "Sales", new BigDecimal("58000.00"), "Suresh Menon", "9876501005", new Address("5 Station Road", "Karimnagar", "Telangana", "505001")),
                new Employee("Ishita Gupta", "Marketing", new BigDecimal("66000.00"), "Meera Nair", "9876501006", new Address("31 Rose Colony", "Nizamabad", "Telangana", "503001")),
                new Employee("Arjun Rao", "Operations", new BigDecimal("69000.00"), "Kiran Rao", "9876501007", new Address("9 Teachers Colony", "Khammam", "Telangana", "507002")),
                new Employee("Sana Khan", "Engineering", new BigDecimal("88000.00"), "Priya Reddy", "9876501008", new Address("42 Pearl Avenue", "Hyderabad", "Telangana", "500034")),
                new Employee("Neel Joshi", "Support", new BigDecimal("49000.00"), "Suresh Menon", "9876501009", new Address("7 Hill Road", "Adilabad", "Telangana", "504001")),
                new Employee("Kavya Das", "Finance", new BigDecimal("76000.00"), "Meera Nair", "9876501010", new Address("19 Sunrise Layout", "Siddipet", "Telangana", "502103"))
            ));
        };
    }
}
