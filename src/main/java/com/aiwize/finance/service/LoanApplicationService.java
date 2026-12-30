
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.LoanApplicationRequestDTO;
import com.aiwize.finance.dto.response.LoanApplicationResponseDTO;

public interface LoanApplicationService {

    // Create Loan Application
    LoanApplicationResponseDTO createLoanApplication(
            LoanApplicationRequestDTO requestDTO);

    // Get All Loan Applications
    List<LoanApplicationResponseDTO> getAllLoanApplications();

    // Get Loan Application By ID
    LoanApplicationResponseDTO getLoanApplicationById(Long applicationId);

    // Update Loan Application
    LoanApplicationResponseDTO updateLoanApplication(
            Long applicationId,
            LoanApplicationRequestDTO requestDTO);

    // Delete Loan Application
    void deleteLoanApplication(Long applicationId);
}
