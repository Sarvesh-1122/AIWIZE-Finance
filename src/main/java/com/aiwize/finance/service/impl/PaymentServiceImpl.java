
package com.aiwize.finance.service.impl;

import com.aiwize.finance.dto.request.PaymentRequestDTO;
import com.aiwize.finance.dto.response.PaymentResponseDTO;
import com.aiwize.finance.entity.EmiSchedule;
import com.aiwize.finance.entity.Loan;
import com.aiwize.finance.entity.Payment;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.EmiScheduleRepository;
import com.aiwize.finance.repository.LoanRepository;
import com.aiwize.finance.repository.PaymentRepository;
import com.aiwize.finance.service.PaymentService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanRepository loanRepository;
    private final EmiScheduleRepository emiScheduleRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            LoanRepository loanRepository,
            EmiScheduleRepository emiScheduleRepository) {

        this.paymentRepository = paymentRepository;
        this.loanRepository = loanRepository;
        this.emiScheduleRepository = emiScheduleRepository;
    }

    @Override
    public PaymentResponseDTO createPayment(PaymentRequestDTO requestDTO) {

        validateTransactionReference(
                requestDTO.getTransactionReference(), null);

        Payment payment = mapToEntity(requestDTO);

        Payment savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponseDTO> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponseDTO getPaymentById(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found: " + paymentId));

        return mapToResponse(payment);
    }

    @Override
    public PaymentResponseDTO updatePayment(
            Long paymentId,
            PaymentRequestDTO requestDTO) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found: " + paymentId));

        validateTransactionReference(
                requestDTO.getTransactionReference(), paymentId);

        Payment updatedPayment = mapToEntity(requestDTO);
        updatedPayment.setPaymentId(payment.getPaymentId());
        updatedPayment.setCreatedAt(payment.getCreatedAt());

        Payment savedPayment = paymentRepository.save(updatedPayment);

        return mapToResponse(savedPayment);
    }

    @Override
    public void deletePayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found: " + paymentId));

        paymentRepository.delete(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponseDTO> getPaymentsByLoanId(Long loanId) {

        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException(
                    "Loan not found: " + loanId);
        }

        return paymentRepository.findByLoanLoanId(loanId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private void validateTransactionReference(
            String transactionReference, Long currentPaymentId) {

        paymentRepository.findByTransactionReference(transactionReference)
                .ifPresent(existing -> {
                    if (currentPaymentId == null ||
                            !existing.getPaymentId().equals(currentPaymentId)) {
                        throw new DuplicateResourceException(
                                "Transaction reference already exists");
                    }
                });
    }

    private Payment mapToEntity(PaymentRequestDTO requestDTO) {

        Payment payment = new Payment();

        payment.setTransactionReference(
                requestDTO.getTransactionReference());
        payment.setAmount(requestDTO.getAmount());
        payment.setPaymentMode(requestDTO.getPaymentMode());
        payment.setPaymentStatus(requestDTO.getPaymentStatus());
        payment.setPaymentDate(requestDTO.getPaymentDate());
        payment.setRemarks(requestDTO.getRemarks());

        Loan loan = loanRepository.findById(requestDTO.getLoanId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan not found: " + requestDTO.getLoanId()));

        payment.setLoan(loan);

        if (requestDTO.getEmiId() != null) {

            EmiSchedule emi = emiScheduleRepository
                    .findById(requestDTO.getEmiId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "EMI not found: " + requestDTO.getEmiId()));

            if (!emi.getLoan().getLoanId().equals(loan.getLoanId())) {
                throw new ResourceNotFoundException(
                        "EMI schedule not found for the selected loan");
            }

            payment.setEmiSchedule(emi);
        }

        return payment;
    }

    private PaymentResponseDTO mapToResponse(Payment payment) {

        PaymentResponseDTO response = new PaymentResponseDTO();

        response.setPaymentId(payment.getPaymentId());
        response.setTransactionReference(
                payment.getTransactionReference());
        response.setAmount(payment.getAmount());
        response.setPaymentMode(payment.getPaymentMode());
        response.setPaymentStatus(payment.getPaymentStatus());
        response.setPaymentDate(payment.getPaymentDate());
        response.setRemarks(payment.getRemarks());

        if (payment.getLoan() != null) {
            response.setLoanId(payment.getLoan().getLoanId());
            response.setLoanAccountNumber(
                    payment.getLoan().getLoanAccountNumber());
        }

        if (payment.getEmiSchedule() != null) {
            response.setEmiId(payment.getEmiSchedule().getEmiId());
            response.setInstallmentNumber(
                    payment.getEmiSchedule().getInstallmentNumber());
        }

        response.setCreatedAt(payment.getCreatedAt());

        return response;
    }
}
