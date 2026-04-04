package com.challenge.api.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

@AllArgsConstructor
@Builder
@Data
@NonNull
public class CreateEmployeeRequest {

    private String firstName;
    private String lastName;
    private String fullName;
    @Min(value = 1, message = "Salary must be greater than 0")
    private int salary;
    @Min(value = 1, message = "Salary must be greater than 0")
    private int age;
    private String jobTitle;
    @Email(message = "Email must be valid")
    private String email;
}
