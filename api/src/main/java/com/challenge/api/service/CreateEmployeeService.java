package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.mapper.EmployeeRequestMapper;
import com.challenge.api.model.request.CreateEmployeeRequest;
import com.challenge.api.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CreateEmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeRequestMapper employeeRequestMapper;

    public CreateEmployeeService(
            EmployeeRepository employeeRepository, EmployeeRequestMapper employeeRequestMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeRequestMapper = employeeRequestMapper;
    }

    public Employee createEmployee(CreateEmployeeRequest request) {
        validate(request);

        Employee employee = employeeRequestMapper.toEmployee(request);
        return employeeRepository.save(employee);
    }

    private void validate(CreateEmployeeRequest request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }

        if (isBlank(request.getFirstName()) || isBlank(request.getLastName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First name and last name are required");
        }

        if (request.getSalary() == null || request.getSalary() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary must be greater than zero");
        }

        if (request.getAge() == null || request.getAge() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age must be greater than zero");
        }

        if (isBlank(request.getJobTitle()) || isBlank(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job title and email are required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
