package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.service.EmailAlreadyExistsException;
import com.challenge.api.service.EmployeeNotFoundException;
import com.challenge.api.service.EmployeeService;
import com.challenge.api.service.EmployeeService.CreateEmployeeRequest;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * REST Controller for Employee operations.
 * Delegates business logic to EmployeeService.
 */
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        try {
            return employeeService.getEmployeeByUuid(uuid);
        } catch (EmployeeNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    public static class CreateRequest {
        public String firstName;
        public String lastName;
        public String fullName;
        public String email;
        public Integer age;
        public String jobTitle;
        public Integer salary;
        public String department;
        public Instant contractHireDate;

        // Convert to service request
        public CreateEmployeeRequest toServiceRequest() {
            var serviceRequest = new CreateEmployeeRequest();
            serviceRequest.setFirstName(this.firstName);
            serviceRequest.setLastName(this.lastName);
            serviceRequest.setFullName(this.fullName);
            serviceRequest.setEmail(this.email);
            serviceRequest.setAge(this.age);
            serviceRequest.setJobTitle(this.jobTitle);
            serviceRequest.setSalary(this.salary);
            serviceRequest.setDepartment(this.department);
            serviceRequest.setContractHireDate(this.contractHireDate);
            return serviceRequest;
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody CreateRequest body) {
        try {
            return employeeService.createEmployee(body.toServiceRequest());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (EmailAlreadyExistsException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
        }
    }
}
