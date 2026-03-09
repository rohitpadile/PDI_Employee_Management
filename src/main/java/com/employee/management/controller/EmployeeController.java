package com.employee.management.controller;

import com.employee.management.dto.EmployeeDTO;
import com.employee.management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Create a new employee
     * POST /v1/employees
     */
    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        System.out.println("i am here");
        EmployeeDTO createdEmployee = employeeService.createEmployee(employeeDTO);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }

    /**
     * Get employee by ID
     * GET /v1/employees/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        EmployeeDTO employee = employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    /**
     * Get all employees with pagination and sorting
     * GET /v1/employees?page=0&size=10&sort=name,asc
     */
    @GetMapping
    public ResponseEntity<Page<EmployeeDTO>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.getAllEmployees(pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Update employee information
     * PUT /v1/employees/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO employeeDTO) {
        EmployeeDTO updatedEmployee = employeeService.updateEmployee(id, employeeDTO);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    /**
     * Delete employee by ID
     * DELETE /v1/employees/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Soft delete employee (mark as inactive)
     * PATCH /v1/employees/{id}/deactivate
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<EmployeeDTO> softDeleteEmployee(@PathVariable Long id) {
        EmployeeDTO deactivatedEmployee = employeeService.softDeleteEmployee(id);
        return new ResponseEntity<>(deactivatedEmployee, HttpStatus.OK);
    }

    /**
     * Get employees by department
     * GET /v1/employees/filter/department?department=IT&page=0&size=10&sort=name,asc
     */
    @GetMapping("/filter/department")
    public ResponseEntity<Page<EmployeeDTO>> getEmployeesByDepartment(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.getEmployeesByDepartment(department, pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Get employees by designation
     * GET /v1/employees/filter/designation?designation=Manager&page=0&size=10&sort=name,asc
     */
    @GetMapping("/filter/designation")
    public ResponseEntity<Page<EmployeeDTO>> getEmployeesByDesignation(
            @RequestParam String designation,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.getEmployeesByDesignation(designation, pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Search employees by name
     * GET /v1/employees/search?name=John&page=0&size=10&sort=name,asc
     */
    @GetMapping("/search")
    public ResponseEntity<Page<EmployeeDTO>> searchEmployeesByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.searchEmployeesByName(name, pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Get employees by salary range
     * GET /v1/employees/filter/salary?minSalary=30000&maxSalary=80000&page=0&size=10&sort=salary,desc
     */
    @GetMapping("/filter/salary")
    public ResponseEntity<Page<EmployeeDTO>> getEmployeesBySalaryRange(
            @RequestParam Double minSalary,
            @RequestParam Double maxSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.getEmployeesBySalaryRange(minSalary, maxSalary, pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Get active employees
     * GET /v1/employees/active?page=0&size=10&sort=name,asc
     */
    @GetMapping("/active")
    public ResponseEntity<Page<EmployeeDTO>> getActiveEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {
        
        Sort.Direction direction = Sort.Direction.fromString(order.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<EmployeeDTO> employees = employeeService.getActiveEmployees(pageable);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
}
