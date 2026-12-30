
package com.aiwize.finance.controller;

import com.aiwize.finance.dto.request.PaymentRequestDTO;
import com.aiwize.finance.dto.response.PaymentResponseDTO;
import com.aiwize.finance.service.PaymentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Create Payment
    @PostMapping
    public ResponseEntity<PaymentResponseDTO> createPayment(
            @Valid @RequestBody PaymentRequestDTO requestDTO) {

        PaymentResponseDTO response =
                paymentService.createPayment(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Payments
    @GetMapping
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments() {

        return ResponseEntity.ok(
                paymentService.getAllPayments()
        );
    }

    // Get Payment By ID
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                paymentService.getPaymentById(paymentId)
        );
    }

    // Update Payment
    @PutMapping("/{paymentId}")
    public ResponseEntity<PaymentResponseDTO> updatePayment(
            @PathVariable Long paymentId,
            @Valid @RequestBody PaymentRequestDTO requestDTO) {

        return ResponseEntity.ok(
                paymentService.updatePayment(paymentId, requestDTO)
        );
    }

    // Delete Payment
    @DeleteMapping("/{paymentId}")
    public ResponseEntity<Void> deletePayment(
            @PathVariable Long paymentId) {

        paymentService.deletePayment(paymentId);

        return ResponseEntity.noContent().build();
    }

    // Get Payments By Loan ID
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByLoanId(
            @PathVariable Long loanId) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByLoanId(loanId)
        );
    }
}
