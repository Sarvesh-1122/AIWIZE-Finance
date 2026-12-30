
package com.aiwize.finance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aiwize.finance.entity.EmiSchedule;

@Repository
public interface EmiScheduleRepository
        extends JpaRepository<EmiSchedule, Long> {

    boolean existsByLoanLoanIdAndInstallmentNumber(
            Long loanId, Integer installmentNumber);

    List<EmiSchedule> findByLoanLoanId(Long loanId);

    List<EmiSchedule> findByPaymentStatus(String paymentStatus);

    Optional<EmiSchedule> findByLoanLoanIdAndInstallmentNumber(
            Long loanId, Integer installmentNumber);
}
