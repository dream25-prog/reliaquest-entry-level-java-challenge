package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.repository.EmployeeRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetAllEmployeesService {

    private final EmployeeRepository employeeRepository;

    public GetAllEmployeesService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
