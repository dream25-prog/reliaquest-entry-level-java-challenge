package com.challenge.api.model.mapper;

import com.challenge.api.model.Employee;
import com.challenge.api.model.response.EmployeeResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public final class EmployeeRequestMapper {

    public static EmployeeResponse buildResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getUuid(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getFullName(),
                employee.getSalary(),
                employee.getAge(),
                employee.getJobTitle(),
                employee.getEmail(),
                employee.getContractHireDate(),
                employee.getContractTerminationDate());
    }
}
