
package com.aiwize.finance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    boolean existsByLoanAccountNumber(String loanAccountNumber);

    Optional<Loan> findByLoanAccountNumber(String loanAccountNumber);

    Optional<Loan> findByLoanApplicationApplicationId(Long applicationId);

    List<Loan> findByCustomerCustomerId(Long customerId);

    List<Loan> findByBranchBranchId(Long branchId);

    List<Loan> findByLoanStatus(String loanStatus);
}
