
package com.aiwize.finance.service;

import com.aiwize.finance.dto.request.LoanDocumentRequestDTO;
import com.aiwize.finance.dto.response.LoanDocumentResponseDTO;

import java.util.List;

public interface LoanDocumentService {

    LoanDocumentResponseDTO uploadDocument(
            LoanDocumentRequestDTO requestDTO);

    List<LoanDocumentResponseDTO> getAllDocuments();

    LoanDocumentResponseDTO getDocumentById(Long documentId);

    LoanDocumentResponseDTO updateDocument(
            Long documentId,
            LoanDocumentRequestDTO requestDTO);

    void deleteDocument(Long documentId);

    List<LoanDocumentResponseDTO> getDocumentsByLoanId(Long loanId);

    List<LoanDocumentResponseDTO> getDocumentsByStatus(
            String verificationStatus);
}
