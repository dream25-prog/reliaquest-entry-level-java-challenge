package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.request.CreateEmployeeRequest;
import com.challenge.api.service.CreateEmployeeService;
import com.challenge.api.service.GetAllEmployeesService;
import com.challenge.api.service.GetEmployeeByUuidService;

import main.java.com.challenge.api.model.request.GetEmployeeByUuidRequest;
import main.java.com.challenge.api.model.response.EmployeeResponse;

import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget
 * to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final GetAllEmployeesService getALlEmployeesService;
    private final GetEmployeeByUuidService getEmployeeByUuidService;
    private final CreateEmployeeService createEmployeeSevice;

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    public List<EmployeeResponse> getAllEmployees() {
        return getAllEmployeesService.getAllEmployees()
                .stream()
                .map(EmployeeResponse::fromEmployee)
                .toList();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public EmployeeResponse getEmployeeByUuid(@PathVariable UUID uuid) {
        GetEmployeeByUuidRequest request = new GetEmployeeByUuidRequest(uuid);
        return EmployeeResponse.fromEmployee(
                getEmployeeByUuidService.getEmployeeByUuid(request));
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(@RequestBody CreateEmployeeRequest request) {
        Employee employee = createEmployeeService.createEmployee(request);
        return EmployeeResponse.fromEmployee(employee);
    }

}
