
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.EmployeeRequestDTO;
import com.aiwize.finance.dto.response.EmployeeResponseDTO;
import com.aiwize.finance.entity.Branch;
import com.aiwize.finance.entity.Employee;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.BranchRepository;
import com.aiwize.finance.repository.EmployeeRepository;
import com.aiwize.finance.service.EmployeeService;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BranchRepository branchRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            BranchRepository branchRepository) {

        this.employeeRepository = employeeRepository;
        this.branchRepository = branchRepository;
    }

    // Create Employee
    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO) {

        if (employeeRepository.existsByEmployeeCode(requestDTO.getEmployeeCode())) {
            throw new DuplicateResourceException("Employee code already exists");
        }

        if (employeeRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (employeeRepository.existsByPhone(requestDTO.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + requestDTO.getBranchId()));

        Employee employee = new Employee();

        employee.setEmployeeCode(requestDTO.getEmployeeCode());
        employee.setFullName(requestDTO.getFullName());
        employee.setEmail(requestDTO.getEmail());
        employee.setPhone(requestDTO.getPhone());
        employee.setDesignation(requestDTO.getDesignation());
        employee.setHireDate(requestDTO.getHireDate());
        employee.setEmploymentStatus(requestDTO.getEmploymentStatus());
        employee.setBranch(branch);

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }

    // Get All Employees
    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get Employee By ID
    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO getEmployeeById(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + employeeId));

        return convertToResponseDTO(employee);
    }

    // Update Employee
    @Override
    public EmployeeResponseDTO updateEmployee(
            Long employeeId, EmployeeRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + employeeId));

        if (employeeRepository.existsByEmployeeCodeAndEmployeeIdNot(
                requestDTO.getEmployeeCode(), employeeId)) {
            throw new DuplicateResourceException("Employee code already exists");
        }

        if (employeeRepository.existsByEmail(requestDTO.getEmail())
                && !employee.getEmail().equals(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (employeeRepository.existsByPhone(requestDTO.getPhone())
                && !employee.getPhone().equals(requestDTO.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + requestDTO.getBranchId()));

        employee.setEmployeeCode(requestDTO.getEmployeeCode());
        employee.setFullName(requestDTO.getFullName());
        employee.setEmail(requestDTO.getEmail());
        employee.setPhone(requestDTO.getPhone());
        employee.setDesignation(requestDTO.getDesignation());
        employee.setHireDate(requestDTO.getHireDate());
        employee.setEmploymentStatus(requestDTO.getEmploymentStatus());
        employee.setBranch(branch);

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(updatedEmployee);
    }

    // Delete Employee
    @Override
    public void deleteEmployee(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + employeeId));

        employeeRepository.delete(employee);
    }

    // Entity to Response DTO Conversion
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        responseDTO.setEmployeeId(employee.getEmployeeId());
        responseDTO.setEmployeeCode(employee.getEmployeeCode());
        responseDTO.setFullName(employee.getFullName());
        responseDTO.setEmail(employee.getEmail());
        responseDTO.setPhone(employee.getPhone());
        responseDTO.setDesignation(employee.getDesignation());
        responseDTO.setHireDate(employee.getHireDate());
        responseDTO.setEmploymentStatus(employee.getEmploymentStatus());
        responseDTO.setCreatedAt(employee.getCreatedAt());

        if (employee.getBranch() != null) {
            responseDTO.setBranchId(employee.getBranch().getBranchId());
            responseDTO.setBranchName(employee.getBranch().getBranchName());
        }

        return responseDTO;
    }
}
