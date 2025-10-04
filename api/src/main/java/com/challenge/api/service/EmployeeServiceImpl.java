package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Service implementation for Employee business operations.
 * Contains all business logic for employee management.
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Map<UUID, EmployeeImpl> STORE = new ConcurrentHashMap<>();

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(STORE.values());
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        var employee = STORE.get(uuid);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee not found with UUID: " + uuid);
        }
        return employee;
    }

    @Override
    public Employee createEmployee(CreateEmployeeRequest request) {
        validateCreateRequest(request);

        checkEmailUniqueness(request.getEmail());

        var employee = buildEmployee(request);

        STORE.put(employee.getUuid(), employee);

        return employee;
    }

    private void validateCreateRequest(CreateEmployeeRequest request) {
        if (request.getFirstName() == null || request.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("firstName is required");
        }
        if (request.getLastName() == null || request.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("lastName is required");
        }
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("email is required");
        }
    }

    private void checkEmailUniqueness(String email) {
        boolean emailExists = STORE.values().stream().anyMatch(e -> e.getEmail().equalsIgnoreCase(email));
        if (emailExists) {
            throw new EmailAlreadyExistsException("Email already exists: " + email);
        }
    }

    private EmployeeImpl buildEmployee(CreateEmployeeRequest request) {
        var employee = new EmployeeImpl();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(
                request.getFullName() != null
                        ? request.getFullName()
                        : request.getFirstName() + " " + request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setSalary(request.getSalary());
        employee.setDepartment(request.getDepartment());
        employee.setContractHireDate(
                request.getContractHireDate() != null ? request.getContractHireDate() : Instant.now());

        return employee;
    }
}
