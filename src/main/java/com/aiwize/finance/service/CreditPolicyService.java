
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.CreditPolicyRequestDTO;
import com.aiwize.finance.dto.response.CreditPolicyResponseDTO;

public interface CreditPolicyService {

    // Create Credit Policy
    CreditPolicyResponseDTO createCreditPolicy(
            CreditPolicyRequestDTO requestDTO);

    // Get All Credit Policies
    List<CreditPolicyResponseDTO> getAllCreditPolicies();

    // Get Credit Policy By ID
    CreditPolicyResponseDTO getCreditPolicyById(Long policyId);

    // Update Credit Policy
    CreditPolicyResponseDTO updateCreditPolicy(
            Long policyId,
            CreditPolicyRequestDTO requestDTO);

    // Delete Credit Policy
    void deleteCreditPolicy(Long policyId);
}
