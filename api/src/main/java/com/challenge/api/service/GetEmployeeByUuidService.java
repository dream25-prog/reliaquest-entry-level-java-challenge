package com.challenge.api.service;

import java.util.UUID;

import com.challenge.api.model.mapper.EmployeeRequestMapper;
import com.challenge.api.model.request.GetEmployeeByUuidRequest;
import com.challenge.api.model.response.EmployeeResponse;
import com.challenge.api.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetEmployeeByUuidService {

    private final EmployeeRepository employeeRepository;

    public EmployeeResponse getEmployeeByUuid(GetEmployeeByUuidRequest request) {
        return employeeRepository.findEmployeeByUuid(request.uuid)
                .map(EmployeeRequestMapper::buildResponse)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "employee not found"));
    }
}
