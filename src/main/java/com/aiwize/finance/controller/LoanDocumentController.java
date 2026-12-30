
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aiwize.finance.dto.request.LoanDocumentRequestDTO;
import com.aiwize.finance.dto.response.LoanDocumentResponseDTO;
import com.aiwize.finance.service.LoanDocumentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loan-documents")
public class LoanDocumentController {

    private final LoanDocumentService loanDocumentService;

    public LoanDocumentController(LoanDocumentService loanDocumentService) {
        this.loanDocumentService = loanDocumentService;
    }

    // Upload document details
    @PostMapping
    public ResponseEntity<LoanDocumentResponseDTO> uploadDocument(
            @Valid @RequestBody LoanDocumentRequestDTO requestDTO) {

        LoanDocumentResponseDTO response =
                loanDocumentService.uploadDocument(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all documents
    @GetMapping
    public ResponseEntity<List<LoanDocumentResponseDTO>> getAllDocuments() {

        return ResponseEntity.ok(
                loanDocumentService.getAllDocuments());
    }

    // Get document by ID
    @GetMapping("/{documentId}")
    public ResponseEntity<LoanDocumentResponseDTO> getDocumentById(
            @PathVariable Long documentId) {

        return ResponseEntity.ok(
                loanDocumentService.getDocumentById(documentId));
    }

    // Update document
    @PutMapping("/{documentId}")
    public ResponseEntity<LoanDocumentResponseDTO> updateDocument(
            @PathVariable Long documentId,
            @Valid @RequestBody LoanDocumentRequestDTO requestDTO) {

        return ResponseEntity.ok(
                loanDocumentService.updateDocument(documentId, requestDTO));
    }

    // Delete document
    @DeleteMapping("/{documentId}")
    public ResponseEntity<Void> deleteDocument(
            @PathVariable Long documentId) {

        loanDocumentService.deleteDocument(documentId);

        return ResponseEntity.noContent().build();
    }

    // Get documents by Loan ID
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<LoanDocumentResponseDTO>> getDocumentsByLoanId(
            @PathVariable Long loanId) {

        return ResponseEntity.ok(
                loanDocumentService.getDocumentsByLoanId(loanId));
    }

    // Get documents by verification status
    @GetMapping("/status/{verificationStatus}")
    public ResponseEntity<List<LoanDocumentResponseDTO>> getDocumentsByStatus(
            @PathVariable String verificationStatus) {

        return ResponseEntity.ok(
                loanDocumentService.getDocumentsByStatus(verificationStatus));
    }
}
