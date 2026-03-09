package com.employee.management.service;

import com.employee.management.dto.EmployeeDTO;
import com.employee.management.exception.DuplicateEmailException;
import com.employee.management.exception.InvalidInputException;
import com.employee.management.exception.ResourceNotFoundException;
import com.employee.management.model.Employee;
import com.employee.management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service

@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Create a new employee
     */
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        // Check if email already exists
        Optional<Employee> existingEmployee = employeeRepository.findByEmail(employeeDTO.getEmail());
        if (existingEmployee.isPresent()) {
            throw new DuplicateEmailException("Employee with email " + employeeDTO.getEmail() + " already exists");
        }

        Employee employee = new Employee();
        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setSalary(employeeDTO.getSalary());
        employee.setDesignation(employeeDTO.getDesignation());
        employee.setIsActive(true);

        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDTO(savedEmployee);
    }

    /**
     * Get employee by ID
     */
    @Transactional(readOnly = true)
    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return convertToDTO(employee);
    }

    /**
     * Get all employees with pagination and sorting
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    /**
     * Update employee information
     */
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        // Check if email is being changed and if it already exists
        if (!employee.getEmail().equals(employeeDTO.getEmail())) {
            Optional<Employee> existingEmployee = employeeRepository.findByEmail(employeeDTO.getEmail());
            if (existingEmployee.isPresent()) {
                throw new DuplicateEmailException("Employee with email " + employeeDTO.getEmail() + " already exists");
            }
        }

        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setSalary(employeeDTO.getSalary());
        employee.setDesignation(employeeDTO.getDesignation());

        if (employeeDTO.getIsActive() != null) {
            employee.setIsActive(employeeDTO.getIsActive());
        }

        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToDTO(updatedEmployee);
    }

    /**
     * Delete employee by ID
     */
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        employeeRepository.delete(employee);
    }

    /**
     * Soft delete employee (mark as inactive)
     */
    public EmployeeDTO softDeleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        employee.setIsActive(false);
        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToDTO(updatedEmployee);
    }

    /**
     * Get employees by department
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> getEmployeesByDepartment(String department, Pageable pageable) {
        if (department == null || department.trim().isEmpty()) {
            throw new InvalidInputException("Department cannot be empty");
        }
        return employeeRepository.findByDepartment(department, pageable)
                .map(this::convertToDTO);
    }

    /**
     * Get employees by designation
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> getEmployeesByDesignation(String designation, Pageable pageable) {
        if (designation == null || designation.trim().isEmpty()) {
            throw new InvalidInputException("Designation cannot be empty");
        }
        return employeeRepository.findByDesignation(designation, pageable)
                .map(this::convertToDTO);
    }

    /**
     * Search employees by name
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> searchEmployeesByName(String name, Pageable pageable) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty");
        }
        return employeeRepository.searchByName(name, pageable)
                .map(this::convertToDTO);
    }

    /**
     * Get employees by salary range
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> getEmployeesBySalaryRange(Double minSalary, Double maxSalary, Pageable pageable) {
        if (minSalary == null || maxSalary == null || minSalary < 0 || maxSalary < 0) {
            throw new InvalidInputException("Salary range values must be valid and non-negative");
        }
        if (minSalary > maxSalary) {
            throw new InvalidInputException("Minimum salary cannot be greater than maximum salary");
        }
        return employeeRepository.findBySalaryRange(minSalary, maxSalary, pageable)
                .map(this::convertToDTO);
    }

    /**
     * Get active employees
     */
    @Transactional(readOnly = true)
    public Page<EmployeeDTO> getActiveEmployees(Pageable pageable) {
        return employeeRepository.findByIsActive(true, pageable)
                .map(this::convertToDTO);
    }

    /**
     * Convert Employee entity to DTO
     */
    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());
        dto.setDesignation(employee.getDesignation());
        dto.setIsActive(employee.getIsActive());
        return dto;
    }
}
