
package com.aiwize.finance.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.EmiScheduleRequestDTO;
import com.aiwize.finance.dto.response.EmiScheduleResponseDTO;
import com.aiwize.finance.entity.EmiSchedule;
import com.aiwize.finance.entity.Loan;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.EmiScheduleRepository;
import com.aiwize.finance.repository.LoanRepository;
import com.aiwize.finance.service.EmiScheduleService;

@Service
@Transactional
public class EmiScheduleServiceImpl implements EmiScheduleService {

    private final EmiScheduleRepository emiScheduleRepository;
    private final LoanRepository loanRepository;

    public EmiScheduleServiceImpl(
            EmiScheduleRepository emiScheduleRepository,
            LoanRepository loanRepository) {

        this.emiScheduleRepository = emiScheduleRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public EmiScheduleResponseDTO createEmiSchedule(
            EmiScheduleRequestDTO requestDTO) {

        validateInstallment(
                requestDTO.getLoanId(),
                requestDTO.getInstallmentNumber(),
                null);

        EmiSchedule emiSchedule = new EmiSchedule();

        mapRequestToEntity(requestDTO, emiSchedule);

        EmiSchedule savedEmi =
                emiScheduleRepository.save(emiSchedule);

        return mapEntityToResponse(savedEmi);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmiScheduleResponseDTO> getAllEmiSchedules() {

        return emiScheduleRepository.findAll()
                .stream()
                .map(this::mapEntityToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EmiScheduleResponseDTO getEmiScheduleById(Long emiId) {

        EmiSchedule emiSchedule = emiScheduleRepository.findById(emiId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "EMI schedule not found"));

        return mapEntityToResponse(emiSchedule);
    }

    @Override
    public EmiScheduleResponseDTO updateEmiSchedule(
            Long emiId,
            EmiScheduleRequestDTO requestDTO) {

        EmiSchedule emiSchedule = emiScheduleRepository.findById(emiId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "EMI schedule not found"));

        validateInstallment(
                requestDTO.getLoanId(),
                requestDTO.getInstallmentNumber(),
                emiId);

        mapRequestToEntity(requestDTO, emiSchedule);

        EmiSchedule updatedEmi =
                emiScheduleRepository.save(emiSchedule);

        return mapEntityToResponse(updatedEmi);
    }

    @Override
    public void deleteEmiSchedule(Long emiId) {

        EmiSchedule emiSchedule = emiScheduleRepository.findById(emiId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "EMI schedule not found"));

        emiScheduleRepository.delete(emiSchedule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmiScheduleResponseDTO> getEmiSchedulesByLoanId(
            Long loanId) {

        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException("Loan not found");
        }

        return emiScheduleRepository.findByLoanLoanId(loanId)
                .stream()
                .map(this::mapEntityToResponse)
                .collect(Collectors.toList());
    }

    private void validateInstallment(
            Long loanId, Integer installmentNumber, Long currentEmiId) {

        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException("Loan not found");
        }

        emiScheduleRepository
                .findByLoanLoanIdAndInstallmentNumber(
                        loanId, installmentNumber)
                .ifPresent(existing -> {
                    if (currentEmiId == null
                            || !existing.getEmiId().equals(currentEmiId)) {
                        throw new DuplicateResourceException(
                                "Installment number already exists for this loan");
                    }
                });
    }

    private void mapRequestToEntity(
            EmiScheduleRequestDTO requestDTO,
            EmiSchedule emiSchedule) {

        Loan loan = loanRepository.findById(requestDTO.getLoanId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        emiSchedule.setInstallmentNumber(
                requestDTO.getInstallmentNumber());

        emiSchedule.setDueDate(requestDTO.getDueDate());
        emiSchedule.setPrincipalAmount(
                requestDTO.getPrincipalAmount());

        emiSchedule.setInterestAmount(
                requestDTO.getInterestAmount());

        emiSchedule.setEmiAmount(requestDTO.getEmiAmount());

        emiSchedule.setPaidAmount(
                requestDTO.getPaidAmount() != null
                        ? requestDTO.getPaidAmount()
                        : BigDecimal.ZERO);

        emiSchedule.setPaymentDate(requestDTO.getPaymentDate());

        emiSchedule.setPaymentStatus(
                requestDTO.getPaymentStatus() != null
                        ? requestDTO.getPaymentStatus()
                        : "PENDING");

        emiSchedule.setLoan(loan);
    }

    private EmiScheduleResponseDTO mapEntityToResponse(
            EmiSchedule emiSchedule) {

        EmiScheduleResponseDTO response =
                new EmiScheduleResponseDTO();

        response.setEmiId(emiSchedule.getEmiId());

        response.setInstallmentNumber(
                emiSchedule.getInstallmentNumber());

        response.setDueDate(emiSchedule.getDueDate());

        response.setPrincipalAmount(
                emiSchedule.getPrincipalAmount());

        response.setInterestAmount(
                emiSchedule.getInterestAmount());

        response.setEmiAmount(emiSchedule.getEmiAmount());

        response.setPaidAmount(emiSchedule.getPaidAmount());

        response.setPaymentDate(emiSchedule.getPaymentDate());

        response.setPaymentStatus(emiSchedule.getPaymentStatus());

        response.setLoanId(
                emiSchedule.getLoan().getLoanId());

        response.setLoanAccountNumber(
                emiSchedule.getLoan().getLoanAccountNumber());

        response.setCreatedAt(emiSchedule.getCreatedAt());

        return response;
    }
}
