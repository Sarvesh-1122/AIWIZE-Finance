
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aiwize.finance.dto.request.LoanRequestDTO;
import com.aiwize.finance.dto.response.LoanResponseDTO;
import com.aiwize.finance.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // Create Loan
    @PostMapping
    public ResponseEntity<LoanResponseDTO> createLoan(
            @Valid @RequestBody LoanRequestDTO requestDTO) {

        LoanResponseDTO response = loanService.createLoan(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Loans
    @GetMapping
    public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {

        return ResponseEntity.ok(loanService.getAllLoans());
    }

    // Get Loan By ID
    @GetMapping("/{loanId}")
    public ResponseEntity<LoanResponseDTO> getLoanById(
            @PathVariable Long loanId) {

        return ResponseEntity.ok(loanService.getLoanById(loanId));
    }

    // Update Loan
    @PutMapping("/{loanId}")
    public ResponseEntity<LoanResponseDTO> updateLoan(
            @PathVariable Long loanId,
            @Valid @RequestBody LoanRequestDTO requestDTO) {

        return ResponseEntity.ok(
                loanService.updateLoan(loanId, requestDTO));
    }

    // Delete Loan
    @DeleteMapping("/{loanId}")
    public ResponseEntity<String> deleteLoan(
            @PathVariable Long loanId) {

        loanService.deleteLoan(loanId);

        return ResponseEntity.ok("Loan deleted successfully");
    }
}
