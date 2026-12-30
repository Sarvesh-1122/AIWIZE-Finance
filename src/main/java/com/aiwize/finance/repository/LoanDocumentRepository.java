
package com.aiwize.finance.repository;

import com.aiwize.finance.entity.LoanDocument;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanDocumentRepository
        extends JpaRepository<LoanDocument, Long> {

    List<LoanDocument> findByLoanLoanId(Long loanId);

    List<LoanDocument> findByDocumentType(String documentType);

    List<LoanDocument> findByVerificationStatus(String verificationStatus);
}
