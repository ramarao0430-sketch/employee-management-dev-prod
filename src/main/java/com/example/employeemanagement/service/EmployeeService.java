package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    private final String environment;

    public EmployeeService(EmployeeRepository repository,
                           @Value("${app.environment:UNKNOWN}") String environment) {
        this.repository = repository;
        this.environment = environment;
    }

    private Employee addEnvironment(Employee employee) {
        employee.setEnvironment(environment);
        return employee;
    }

    public List<Employee> findAll() {
        return repository.findAll().stream().map(this::addEnvironment).toList();
    }

    public Employee findById(Long id) {
        return addEnvironment(repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found: " + id)));
    }

    public Employee create(Employee employee) {
        employee.setName(employee.getName().trim());
        return addEnvironment(repository.save(employee));
    }

    public Employee update(Long id, Employee request) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found: " + id));
        employee.setName(request.getName());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());
        employee.setManagerName(request.getManagerName());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setAddress(request.getAddress());
        return addEnvironment(repository.save(employee));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id);
        }
        repository.deleteById(id);
    }

    public List<Employee> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department)
                .stream().map(this::addEnvironment).toList();
    }
}
