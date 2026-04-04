package com.challenge.api.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.challenge.api.model.Employee;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    private final Map<UUID, Employee> storeEmployeeData = new HashMap<>();

    public List<Employee> findEmployees() {
        return new ArrayList<>(storeEmployeeData.values());
    }

    public Optional<Employee> findEmployeeByUuid(UUID uuid) {
        return Optional.ofNullable(employeeStore.get(uuid));
    }

    public Employee createEmployeeData(Employee employee) {
        storeEmployeeData.put(employee.uuid, employee);
        return employee;
    }
}
