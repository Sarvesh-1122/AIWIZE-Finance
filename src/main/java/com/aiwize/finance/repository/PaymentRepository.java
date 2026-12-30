
package com.aiwize.finance.repository;

import com.aiwize.finance.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    boolean existsByTransactionReference(String transactionReference);

    Optional<Payment> findByTransactionReference(String transactionReference);

    List<Payment> findByLoanLoanId(Long loanId);

    List<Payment> findByPaymentStatus(String paymentStatus);

    List<Payment> findByPaymentMode(String paymentMode);

    List<Payment> findByEmiScheduleEmiId(Long emiId);
}
