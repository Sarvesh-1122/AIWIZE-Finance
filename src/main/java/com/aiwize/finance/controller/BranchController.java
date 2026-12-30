
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aiwize.finance.dto.request.BranchRequestDTO;
import com.aiwize.finance.dto.response.BranchResponseDTO;
import com.aiwize.finance.service.BranchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchService branchService;

    // Constructor Injection
    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    // Create Branch
    @PostMapping
    public ResponseEntity<BranchResponseDTO> createBranch(
            @Valid @RequestBody BranchRequestDTO requestDTO) {

        BranchResponseDTO response =
                branchService.createBranch(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Branches
    @GetMapping
    public ResponseEntity<List<BranchResponseDTO>> getAllBranches() {

        List<BranchResponseDTO> branches =
                branchService.getAllBranches();

        return ResponseEntity.ok(branches);
    }

    // Get Branch By ID
    @GetMapping("/{branchId}")
    public ResponseEntity<BranchResponseDTO> getBranchById(
            @PathVariable Long branchId) {

        BranchResponseDTO response =
                branchService.getBranchById(branchId);

        return ResponseEntity.ok(response);
    }

    // Update Branch
    @PutMapping("/{branchId}")
    public ResponseEntity<BranchResponseDTO> updateBranch(
            @PathVariable Long branchId,
            @Valid @RequestBody BranchRequestDTO requestDTO) {

        BranchResponseDTO response =
                branchService.updateBranch(branchId, requestDTO);

        return ResponseEntity.ok(response);
    }

    // Delete Branch
    @DeleteMapping("/{branchId}")
    public ResponseEntity<String> deleteBranch(
            @PathVariable Long branchId) {

        branchService.deleteBranch(branchId);

        return ResponseEntity.ok("Branch deleted successfully");
    }
}
