
package com.aiwize.finance.controller;

import com.aiwize.finance.dto.request.EmiScheduleRequestDTO;
import com.aiwize.finance.dto.response.EmiScheduleResponseDTO;
import com.aiwize.finance.service.EmiScheduleService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emi-schedules")
public class EmiScheduleController {

    private final EmiScheduleService emiScheduleService;

    public EmiScheduleController(EmiScheduleService emiScheduleService) {
        this.emiScheduleService = emiScheduleService;
    }

    // Create EMI Schedule
    @PostMapping
    public ResponseEntity<EmiScheduleResponseDTO> createEmiSchedule(
            @Valid @RequestBody EmiScheduleRequestDTO requestDTO) {

        EmiScheduleResponseDTO response =
                emiScheduleService.createEmiSchedule(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All EMI Schedules
    @GetMapping
    public ResponseEntity<List<EmiScheduleResponseDTO>> getAllEmiSchedules() {

        return ResponseEntity.ok(
                emiScheduleService.getAllEmiSchedules()
        );
    }

    // Get EMI Schedule By ID
    @GetMapping("/{emiId}")
    public ResponseEntity<EmiScheduleResponseDTO> getEmiScheduleById(
            @PathVariable Long emiId) {

        return ResponseEntity.ok(
                emiScheduleService.getEmiScheduleById(emiId)
        );
    }

    // Update EMI Schedule
    @PutMapping("/{emiId}")
    public ResponseEntity<EmiScheduleResponseDTO> updateEmiSchedule(
            @PathVariable Long emiId,
            @Valid @RequestBody EmiScheduleRequestDTO requestDTO) {

        return ResponseEntity.ok(
                emiScheduleService.updateEmiSchedule(emiId, requestDTO)
        );
    }

    // Delete EMI Schedule
    @DeleteMapping("/{emiId}")
    public ResponseEntity<Void> deleteEmiSchedule(
            @PathVariable Long emiId) {

        emiScheduleService.deleteEmiSchedule(emiId);

        return ResponseEntity.noContent().build();
    }

    // Get EMI Schedules By Loan ID
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<EmiScheduleResponseDTO>> getEmiSchedulesByLoanId(
            @PathVariable Long loanId) {

        return ResponseEntity.ok(
                emiScheduleService.getEmiSchedulesByLoanId(loanId)
        );
    }
}
