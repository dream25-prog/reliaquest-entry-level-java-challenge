package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.request.CreateEmployeeRequest;
import com.challenge.api.model.request.GetEmployeeByUuidRequest;
import com.challenge.api.model.response.EmployeeResponse;
import jakarta.validation.Valid;
import com.challenge.api.service.CreateEmployeeService;
import com.challenge.api.service.GetAllEmployeesService;
import com.challenge.api.service.GetEmployeeByUuidService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing employee endpoints backed by an in-memory repository.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final GetAllEmployeesService getAllEmployeesService;
    private final GetEmployeeByUuidService getEmployeeByUuidService;
    private final CreateEmployeeService createEmployeeService;

    public EmployeeController(
            GetAllEmployeesService getAllEmployeesService,
            GetEmployeeByUuidService getEmployeeByUuidService,
            CreateEmployeeService createEmployeeService) {
        this.getAllEmployeesService = getAllEmployeesService;
        this.getEmployeeByUuidService = getEmployeeByUuidService;
        this.createEmployeeService = createEmployeeService;
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        return getAllEmployeesService.getAllEmployees();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        GetEmployeeByUuidRequest request = new GetEmployeeByUuidRequest(uuid);
        return getEmployeeByUuidService.getEmployeeByUuid(request.getUuid());
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody @Valid CreateEmployeeRequest request) {
        Employee employee = createEmployeeService.createEmployee(request);
        EmployeeResponse response = EmployeeResponse.fromEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
