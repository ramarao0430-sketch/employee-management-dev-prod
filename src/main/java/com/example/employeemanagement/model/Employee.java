package com.example.employeemanagement.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String department;

    @NotNull
    @DecimalMin("0.00")
    @Digits(integer = 10, fraction = 2)
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    @NotBlank
    @Size(max = 100)
    @Column(name = "manager_name", nullable = false, length = 100)
    private String managerName;

    @NotBlank
    @Pattern(regexp = "^[0-9]{10}$", message = "phoneNumber must contain exactly 10 digits")
    @Column(name = "phone_number", nullable = false, length = 10)
    private String phoneNumber;

    @Embedded
    @Valid
    private Address address;

    // Response-only deployment label; never stored in the employees table.
    @Transient
    private String environment;

    protected Employee() {}

    public Employee(String name, String department, BigDecimal salary, String managerName,
                    String phoneNumber, Address address) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.managerName = managerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
}
