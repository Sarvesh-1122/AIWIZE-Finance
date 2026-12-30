package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.BranchRequestDTO;
import com.aiwize.finance.dto.response.BranchResponseDTO;

public interface BranchService {

    // Create a new branch
    BranchResponseDTO createBranch(BranchRequestDTO requestDTO);

    // Get all branches
    List<BranchResponseDTO> getAllBranches();

    // Get branch by ID
    BranchResponseDTO getBranchById(Long branchId);

    // Update existing branch
    BranchResponseDTO updateBranch(Long branchId, BranchRequestDTO requestDTO);

    // Delete branch by ID
    void deleteBranch(Long branchId);
}
