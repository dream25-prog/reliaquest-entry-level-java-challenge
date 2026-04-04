package com.challenge.api.model.mapper;

import com.challenge.api.model.Employee;
import com.challenge.api.model.request.CreateEmployeeRequest;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class EmployeeRequestMapper {

    public Employee toEmployee(CreateEmployeeRequest request) {
        return Employee.builder()
                .uuid(UUID.randomUUID())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .fullName(buildFullName(request.getFirstName(), request.getLastName()))
                .salary(request.getSalary())
                .age(request.getAge())
                .jobTitle(request.getJobTitle())
                .email(request.getEmail())
                .contractHireDate(Instant.now())
                .contractTerminationDate(null)
                .build();
    }

    private String buildFullName(String firstName, String lastName) {
        String safeFirstName = firstName == null ? "" : firstName.trim();
        String safeLastName = lastName == null ? "" : lastName.trim();

        return (safeFirstName + " " + safeLastName).trim();
    }
}
