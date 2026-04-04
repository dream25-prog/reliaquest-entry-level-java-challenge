package com.challenge.api.service;

import java.util.List;

import com.challenge.api.model.mapper.EmployeeRequestMapper;
import com.challenge.api.repository.EmployeeRepository;

import main.java.com.challenge.api.model.response.EmployeeResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetAllEmployeesService {

    private final EmployeeRepository employeeRepository;

    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findEmployees.stream
                .map(EmployeeRequestMapper::buildResponse)
                .toList();
    }
}
