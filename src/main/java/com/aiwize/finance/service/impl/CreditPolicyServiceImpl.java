
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.CreditPolicyRequestDTO;
import com.aiwize.finance.dto.response.CreditPolicyResponseDTO;
import com.aiwize.finance.entity.CreditPolicy;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.CreditPolicyRepository;
import com.aiwize.finance.service.CreditPolicyService;

@Service
@Transactional
public class CreditPolicyServiceImpl implements CreditPolicyService {

    private final CreditPolicyRepository creditPolicyRepository;

    public CreditPolicyServiceImpl(
            CreditPolicyRepository creditPolicyRepository) {
        this.creditPolicyRepository = creditPolicyRepository;
    }

    // Create Credit Policy
    @Override
    public CreditPolicyResponseDTO createCreditPolicy(
            CreditPolicyRequestDTO requestDTO) {

        if (creditPolicyRepository.existsByPolicyCode(
                requestDTO.getPolicyCode())) {
            throw new DuplicateResourceException(
                    "Policy code already exists");
        }

        CreditPolicy policy = new CreditPolicy();
        copyRequestToEntity(requestDTO, policy);

        CreditPolicy savedPolicy = creditPolicyRepository.save(policy);

        return convertToResponseDTO(savedPolicy);
    }

    // Get All Credit Policies
    @Override
    @Transactional(readOnly = true)
    public List<CreditPolicyResponseDTO> getAllCreditPolicies() {

        return creditPolicyRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get Credit Policy By ID
    @Override
    @Transactional(readOnly = true)
    public CreditPolicyResponseDTO getCreditPolicyById(Long policyId) {

        CreditPolicy policy = creditPolicyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Credit Policy not found with ID: " + policyId));

        return convertToResponseDTO(policy);
    }

    // Update Credit Policy
    @Override
    public CreditPolicyResponseDTO updateCreditPolicy(
            Long policyId,
            CreditPolicyRequestDTO requestDTO) {

        CreditPolicy policy = creditPolicyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Credit Policy not found with ID: " + policyId));

        if (creditPolicyRepository.existsByPolicyCode(
                requestDTO.getPolicyCode())
                && !policy.getPolicyCode().equals(
                        requestDTO.getPolicyCode())) {

            throw new DuplicateResourceException(
                    "Policy code already exists");
        }

        copyRequestToEntity(requestDTO, policy);

        CreditPolicy updatedPolicy = creditPolicyRepository.save(policy);

        return convertToResponseDTO(updatedPolicy);
    }

    // Delete Credit Policy
    @Override
    public void deleteCreditPolicy(Long policyId) {

        CreditPolicy policy = creditPolicyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Credit Policy not found with ID: " + policyId));

        creditPolicyRepository.delete(policy);
    }

    // Copy DTO data into Entity
    private void copyRequestToEntity(
            CreditPolicyRequestDTO requestDTO,
            CreditPolicy policy) {

        policy.setPolicyName(requestDTO.getPolicyName());
        policy.setPolicyCode(requestDTO.getPolicyCode());
        policy.setMinLoanAmount(requestDTO.getMinLoanAmount());
        policy.setMaxLoanAmount(requestDTO.getMaxLoanAmount());
        policy.setInterestRate(requestDTO.getInterestRate());
        policy.setMinCreditScore(requestDTO.getMinCreditScore());
        policy.setMaxTenureMonths(requestDTO.getMaxTenureMonths());
        policy.setActive(requestDTO.getActive());
    }

    // Convert Entity into Response DTO
    private CreditPolicyResponseDTO convertToResponseDTO(
            CreditPolicy policy) {

        CreditPolicyResponseDTO responseDTO =
                new CreditPolicyResponseDTO();

        responseDTO.setPolicyId(policy.getPolicyId());
        responseDTO.setPolicyName(policy.getPolicyName());
        responseDTO.setPolicyCode(policy.getPolicyCode());
        responseDTO.setMinLoanAmount(policy.getMinLoanAmount());
        responseDTO.setMaxLoanAmount(policy.getMaxLoanAmount());
        responseDTO.setInterestRate(policy.getInterestRate());
        responseDTO.setMinCreditScore(policy.getMinCreditScore());
        responseDTO.setMaxTenureMonths(policy.getMaxTenureMonths());
        responseDTO.setActive(policy.getActive());
        responseDTO.setCreatedAt(policy.getCreatedAt());

        return responseDTO;
    }
}
