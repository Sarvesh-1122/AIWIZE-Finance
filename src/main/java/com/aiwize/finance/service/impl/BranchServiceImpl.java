
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.BranchRequestDTO;
import com.aiwize.finance.dto.response.BranchResponseDTO;
import com.aiwize.finance.entity.Branch;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.BranchRepository;
import com.aiwize.finance.service.BranchService;

@Service
@Transactional
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;

    public BranchServiceImpl(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    // Create Branch
    @Override
    public BranchResponseDTO createBranch(BranchRequestDTO requestDTO) {

        Branch branch = new Branch();

        branch.setBranchName(requestDTO.getBranchName());
        branch.setBranchCode(requestDTO.getBranchCode());
        branch.setIfscCode(requestDTO.getIfscCode());
        branch.setAddress(requestDTO.getAddress());
        branch.setCity(requestDTO.getCity());
        branch.setState(requestDTO.getState());
        branch.setPincode(requestDTO.getPincode());
        branch.setPhone(requestDTO.getPhone());

        Branch savedBranch = branchRepository.save(branch);

        return convertToResponseDTO(savedBranch);
    }

    // Get All Branches
    @Override
    @Transactional(readOnly = true)
    public List<BranchResponseDTO> getAllBranches() {

        return branchRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get Branch By ID
    @Override
    @Transactional(readOnly = true)
    public BranchResponseDTO getBranchById(Long branchId) {

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + branchId));

        return convertToResponseDTO(branch);
    }

    // Update Branch
    @Override
    public BranchResponseDTO updateBranch(
            Long branchId, BranchRequestDTO requestDTO) {

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + branchId));

        branch.setBranchName(requestDTO.getBranchName());
        branch.setBranchCode(requestDTO.getBranchCode());
        branch.setIfscCode(requestDTO.getIfscCode());
        branch.setAddress(requestDTO.getAddress());
        branch.setCity(requestDTO.getCity());
        branch.setState(requestDTO.getState());
        branch.setPincode(requestDTO.getPincode());
        branch.setPhone(requestDTO.getPhone());

        Branch updatedBranch = branchRepository.save(branch);

        return convertToResponseDTO(updatedBranch);
    }

    // Delete Branch
    @Override
    public void deleteBranch(Long branchId) {

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + branchId));

        branchRepository.delete(branch);
    }

    // Entity to Response DTO Conversion
    private BranchResponseDTO convertToResponseDTO(Branch branch) {

        BranchResponseDTO responseDTO = new BranchResponseDTO();

        responseDTO.setBranchId(branch.getBranchId());
        responseDTO.setBranchName(branch.getBranchName());
        responseDTO.setBranchCode(branch.getBranchCode());
        responseDTO.setIfscCode(branch.getIfscCode());
        responseDTO.setAddress(branch.getAddress());
        responseDTO.setCity(branch.getCity());
        responseDTO.setState(branch.getState());
        responseDTO.setPincode(branch.getPincode());
        responseDTO.setPhone(branch.getPhone());
        responseDTO.setCreatedAt(branch.getCreatedAt());

        return responseDTO;
    }
}
