package com.challenge.api.service;

import java.time.Instant;
import java.util.UUID;

import com.challenge.api.model.Employee;
import com.challenge.api.model.mapper.EmployeeRequestMapper;
import com.challenge.api.model.request.CreateEmployeeRequest;
import com.challenge.api.model.response.EmployeeResponse;
import com.challenge.api.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateEmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {

        Employee employee = Employee.builder()
                .uuid(UUID.randomUUID())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .fullName(request.fullName())
                .salary(request.salary())
                .age(request.age())
                .jobTitle(request.jobTitle())
                .email(request.email())
                .contractHireDate(Instant.now())
                .build();

        employeeRepository.createEmployeeData(employee);
        return EmployeeRequestMapper.buildResponse(employee);

    }
}
