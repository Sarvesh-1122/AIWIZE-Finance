
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aiwize.finance.dto.request.LoanApplicationRequestDTO;
import com.aiwize.finance.dto.response.LoanApplicationResponseDTO;
import com.aiwize.finance.service.LoanApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loan-applications")
public class LoanApplicationController {

    private final LoanApplicationService applicationService;

    public LoanApplicationController(
            LoanApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Create Loan Application
    @PostMapping
    public ResponseEntity<LoanApplicationResponseDTO> createLoanApplication(
            @Valid @RequestBody LoanApplicationRequestDTO requestDTO) {

        LoanApplicationResponseDTO response =
                applicationService.createLoanApplication(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Loan Applications
    @GetMapping
    public ResponseEntity<List<LoanApplicationResponseDTO>> getAllLoanApplications() {

        return ResponseEntity.ok(
                applicationService.getAllLoanApplications());
    }

    // Get Loan Application By ID
    @GetMapping("/{applicationId}")
    public ResponseEntity<LoanApplicationResponseDTO> getLoanApplicationById(
            @PathVariable Long applicationId) {

        return ResponseEntity.ok(
                applicationService.getLoanApplicationById(applicationId));
    }

    // Update Loan Application
    @PutMapping("/{applicationId}")
    public ResponseEntity<LoanApplicationResponseDTO> updateLoanApplication(
            @PathVariable Long applicationId,
            @Valid @RequestBody LoanApplicationRequestDTO requestDTO) {

        return ResponseEntity.ok(
                applicationService.updateLoanApplication(
                        applicationId, requestDTO));
    }

    // Delete Loan Application
    @DeleteMapping("/{applicationId}")
    public ResponseEntity<String> deleteLoanApplication(
            @PathVariable Long applicationId) {

        applicationService.deleteLoanApplication(applicationId);

        return ResponseEntity.ok("Loan application deleted successfully");
    }
}
