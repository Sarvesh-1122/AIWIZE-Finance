
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.EmployeeRequestDTO;
import com.aiwize.finance.dto.response.EmployeeResponseDTO;

public interface EmployeeService {

    // Create Employee
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO);

    // Get All Employees
    List<EmployeeResponseDTO> getAllEmployees();

    // Get Employee By ID
    EmployeeResponseDTO getEmployeeById(Long employeeId);

    // Update Employee
    EmployeeResponseDTO updateEmployee(
            Long employeeId, EmployeeRequestDTO requestDTO);

    // Delete Employee
    void deleteEmployee(Long employeeId);

}
