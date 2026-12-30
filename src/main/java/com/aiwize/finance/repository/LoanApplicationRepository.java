
package com.aiwize.finance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.LoanApplication;

@Repository
public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Long> {

    boolean existsByApplicationNumber(String applicationNumber);

    List<LoanApplication> findByCustomerCustomerId(Long customerId);

    List<LoanApplication> findByBranchBranchId(Long branchId);

    List<LoanApplication> findByApplicationStatus(String applicationStatus);

    List<LoanApplication> findByAssignedEmployeeEmployeeId(Long employeeId);
}
