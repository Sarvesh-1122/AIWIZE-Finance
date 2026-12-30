
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.LoanRequestDTO;
import com.aiwize.finance.dto.response.LoanResponseDTO;

public interface LoanService {

    LoanResponseDTO createLoan(LoanRequestDTO requestDTO);

    List<LoanResponseDTO> getAllLoans();

    LoanResponseDTO getLoanById(Long loanId);

    LoanResponseDTO updateLoan(Long loanId, LoanRequestDTO requestDTO);

    void deleteLoan(Long loanId);
}
