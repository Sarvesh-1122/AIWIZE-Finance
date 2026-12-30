
package com.aiwize.finance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    boolean existsByEmployeeCode(String employeeCode);

    boolean existsByEmployeeCodeAndEmployeeIdNot(
            String employeeCode, Long employeeId);

    List<Employee> findByBranchBranchId(Long branchId);

    List<Employee> findByDesignation(String designation);

    List<Employee> findByEmploymentStatus(String employmentStatus);
}
