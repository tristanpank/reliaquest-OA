package com.challenge.api.service;

import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

/**
 * Service interface for Employee business operations.
 * Defines the contract for employee management functionality.
 */
public interface EmployeeService {

    /**
     * Retrieves all employees.
     * @return List of all employees
     */
    List<Employee> getAllEmployees();

    /**
     * Retrieves a single employee by UUID.
     * @param uuid The employee's unique identifier
     * @return The employee if found
     * @throws EmployeeNotFoundException if employee doesn't exist
     */
    Employee getEmployeeByUuid(UUID uuid);

    /**
     * Creates a new employee.
     * @param request The employee creation request
     * @return The newly created employee
     * @throws IllegalArgumentException if required fields are missing
     * @throws EmailAlreadyExistsException if email is already in use
     */
    Employee createEmployee(CreateEmployeeRequest request);

    /**
     * Data transfer object for employee creation requests.
     */
    class CreateEmployeeRequest {
        private String firstName;
        private String lastName;
        private String fullName;
        private String email;
        private Integer age;
        private String jobTitle;
        private Integer salary;
        private String department;
        private java.time.Instant contractHireDate;

        // Getters and setters
        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }

        public String getJobTitle() {
            return jobTitle;
        }

        public void setJobTitle(String jobTitle) {
            this.jobTitle = jobTitle;
        }

        public Integer getSalary() {
            return salary;
        }

        public void setSalary(Integer salary) {
            this.salary = salary;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public java.time.Instant getContractHireDate() {
            return contractHireDate;
        }

        public void setContractHireDate(java.time.Instant contractHireDate) {
            this.contractHireDate = contractHireDate;
        }
    }
}
