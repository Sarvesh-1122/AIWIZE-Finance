
package com.aiwize.finance.service.impl;

import com.aiwize.finance.dto.request.LoanDocumentRequestDTO;
import com.aiwize.finance.dto.response.LoanDocumentResponseDTO;
import com.aiwize.finance.entity.Loan;
import com.aiwize.finance.entity.LoanDocument;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.LoanDocumentRepository;
import com.aiwize.finance.repository.LoanRepository;
import com.aiwize.finance.service.LoanDocumentService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LoanDocumentServiceImpl implements LoanDocumentService {

    private final LoanDocumentRepository loanDocumentRepository;
    private final LoanRepository loanRepository;

    public LoanDocumentServiceImpl(
            LoanDocumentRepository loanDocumentRepository,
            LoanRepository loanRepository) {

        this.loanDocumentRepository = loanDocumentRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public LoanDocumentResponseDTO uploadDocument(
            LoanDocumentRequestDTO requestDTO) {

        LoanDocument document = mapToEntity(requestDTO);

        LoanDocument savedDocument =
                loanDocumentRepository.save(document);

        return mapToResponse(savedDocument);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDocumentResponseDTO> getAllDocuments() {

        return loanDocumentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LoanDocumentResponseDTO getDocumentById(Long documentId) {

        LoanDocument document =
                loanDocumentRepository.findById(documentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Document not found: " + documentId));

        return mapToResponse(document);
    }

    @Override
    public LoanDocumentResponseDTO updateDocument(
            Long documentId,
            LoanDocumentRequestDTO requestDTO) {

        LoanDocument existingDocument =
                loanDocumentRepository.findById(documentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Document not found: " + documentId));

        LoanDocument updatedDocument = mapToEntity(requestDTO);

        updatedDocument.setDocumentId(existingDocument.getDocumentId());
        updatedDocument.setUploadedAt(existingDocument.getUploadedAt());

        LoanDocument savedDocument =
                loanDocumentRepository.save(updatedDocument);

        return mapToResponse(savedDocument);
    }

    @Override
    public void deleteDocument(Long documentId) {

        LoanDocument document =
                loanDocumentRepository.findById(documentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Document not found: " + documentId));

        loanDocumentRepository.delete(document);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDocumentResponseDTO> getDocumentsByLoanId(
            Long loanId) {

        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException(
                    "Loan not found: " + loanId);
        }

        return loanDocumentRepository.findByLoanLoanId(loanId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDocumentResponseDTO> getDocumentsByStatus(
            String verificationStatus) {

        return loanDocumentRepository
                .findByVerificationStatus(verificationStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private LoanDocument mapToEntity(
            LoanDocumentRequestDTO requestDTO) {

        LoanDocument document = new LoanDocument();

        document.setDocumentType(requestDTO.getDocumentType());
        document.setDocumentName(requestDTO.getDocumentName());
        document.setFilePath(requestDTO.getFilePath());
        document.setFileSize(requestDTO.getFileSize());
        document.setContentType(requestDTO.getContentType());

        document.setVerificationStatus(
                requestDTO.getVerificationStatus() == null
                        || requestDTO.getVerificationStatus().isBlank()
                        ? "PENDING"
                        : requestDTO.getVerificationStatus());

        document.setRemarks(requestDTO.getRemarks());

        Loan loan = loanRepository.findById(requestDTO.getLoanId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan not found: " + requestDTO.getLoanId()));

        document.setLoan(loan);

        return document;
    }

    private LoanDocumentResponseDTO mapToResponse(
            LoanDocument document) {

        LoanDocumentResponseDTO response =
                new LoanDocumentResponseDTO();

        response.setDocumentId(document.getDocumentId());
        response.setDocumentType(document.getDocumentType());
        response.setDocumentName(document.getDocumentName());
        response.setFilePath(document.getFilePath());
        response.setFileSize(document.getFileSize());
        response.setContentType(document.getContentType());
        response.setVerificationStatus(
                document.getVerificationStatus());
        response.setRemarks(document.getRemarks());
        response.setUploadedAt(document.getUploadedAt());

        if (document.getLoan() != null) {
            response.setLoanId(document.getLoan().getLoanId());
            response.setLoanAccountNumber(
                    document.getLoan().getLoanAccountNumber());
        }

        return response;
    }
}
