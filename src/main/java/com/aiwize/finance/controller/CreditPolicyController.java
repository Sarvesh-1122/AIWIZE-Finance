
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.aiwize.finance.dto.request.CreditPolicyRequestDTO;
import com.aiwize.finance.dto.response.CreditPolicyResponseDTO;
import com.aiwize.finance.service.CreditPolicyService;

@RestController
@RequestMapping("/api/credit-policies")
public class CreditPolicyController {

    private final CreditPolicyService creditPolicyService;

    public CreditPolicyController(CreditPolicyService creditPolicyService) {
        this.creditPolicyService = creditPolicyService;
    }

    // Create Credit Policy
    @PostMapping
    public ResponseEntity<CreditPolicyResponseDTO> createCreditPolicy(
            @Valid @RequestBody CreditPolicyRequestDTO requestDTO) {

        CreditPolicyResponseDTO response =
                creditPolicyService.createCreditPolicy(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Credit Policies
    @GetMapping
    public ResponseEntity<List<CreditPolicyResponseDTO>> getAllCreditPolicies() {

        return ResponseEntity.ok(
                creditPolicyService.getAllCreditPolicies());
    }

    // Get Credit Policy By ID
    @GetMapping("/{policyId}")
    public ResponseEntity<CreditPolicyResponseDTO> getCreditPolicyById(
            @PathVariable Long policyId) {

        return ResponseEntity.ok(
                creditPolicyService.getCreditPolicyById(policyId));
    }

    // Update Credit Policy
    @PutMapping("/{policyId}")
    public ResponseEntity<CreditPolicyResponseDTO> updateCreditPolicy(
            @PathVariable Long policyId,
            @Valid @RequestBody CreditPolicyRequestDTO requestDTO) {

        return ResponseEntity.ok(
                creditPolicyService.updateCreditPolicy(policyId, requestDTO));
    }

    // Delete Credit Policy
    @DeleteMapping("/{policyId}")
    public ResponseEntity<String> deleteCreditPolicy(
            @PathVariable Long policyId) {

        creditPolicyService.deleteCreditPolicy(policyId);

        return ResponseEntity.ok("Credit Policy deleted successfully");
    }
}
