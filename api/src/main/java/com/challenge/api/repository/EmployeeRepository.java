package com.challenge.api.repository;

import com.challenge.api.model.Employee;
import jakarta.annotation.PostConstruct;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    private final ConcurrentMap<UUID, Employee> employees = new ConcurrentHashMap<>();

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Optional<Employee> findByUuid(UUID uuid) {
        return Optional.ofNullable(employees.get(uuid));
    }

    public Employee save(Employee employee) {
        employees.put(employee.getUuid(), employee);
        return employee;
    }

    @PostConstruct
    void seedEmployees() {
        save(Employee.builder()
                .uuid(UUID.fromString("3b0d8c7c-cd4d-4d96-8556-7cf8f83ef111"))
                .firstName("Ava")
                .lastName("Patel")
                .fullName("Ava Patel")
                .salary(92000)
                .age(29)
                .jobTitle("Software Engineer")
                .email("ava.patel@example.com")
                .contractHireDate(Instant.parse("2022-02-14T09:00:00Z"))
                .build());

        save(Employee.builder()
                .uuid(UUID.fromString("e4d911a8-5d08-4df4-b3d7-4eb61a6a1222"))
                .firstName("Noah")
                .lastName("Kim")
                .fullName("Noah Kim")
                .salary(105000)
                .age(34)
                .jobTitle("Engineering Manager")
                .email("noah.kim@example.com")
                .contractHireDate(Instant.parse("2020-08-03T09:00:00Z"))
                .build());
    }
}
