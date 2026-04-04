package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.repository.EmployeeRepository;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GetEmployeeByUuidService {

    private final EmployeeRepository employeeRepository;

    public GetEmployeeByUuidService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return employeeRepository
                .findByUuid(uuid)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }
}
