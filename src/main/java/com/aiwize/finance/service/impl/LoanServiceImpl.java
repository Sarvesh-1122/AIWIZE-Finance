
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.LoanRequestDTO;
import com.aiwize.finance.dto.response.LoanResponseDTO;
import com.aiwize.finance.entity.Branch;
import com.aiwize.finance.entity.Customer;
import com.aiwize.finance.entity.Loan;
import com.aiwize.finance.entity.LoanApplication;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.BranchRepository;
import com.aiwize.finance.repository.CustomerRepository;
import com.aiwize.finance.repository.LoanApplicationRepository;
import com.aiwize.finance.repository.LoanRepository;
import com.aiwize.finance.service.LoanService;

@Service
@Transactional
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanApplicationRepository applicationRepository;
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;

    public LoanServiceImpl(
            LoanRepository loanRepository,
            LoanApplicationRepository applicationRepository,
            CustomerRepository customerRepository,
            BranchRepository branchRepository) {

        this.loanRepository = loanRepository;
        this.applicationRepository = applicationRepository;
        this.customerRepository = customerRepository;
        this.branchRepository = branchRepository;
    }

    @Override
    public LoanResponseDTO createLoan(LoanRequestDTO requestDTO) {

        if (loanRepository.existsByLoanAccountNumber(
                requestDTO.getLoanAccountNumber())) {
            throw new DuplicateResourceException(
                    "Loan account number already exists");
        }

        Loan loan = new Loan();
        mapRequestToEntity(requestDTO, loan);

        return mapEntityToResponse(loanRepository.save(loan));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getAllLoans() {

        return loanRepository.findAll()
                .stream()
                .map(this::mapEntityToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LoanResponseDTO getLoanById(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        return mapEntityToResponse(loan);
    }

    @Override
    public LoanResponseDTO updateLoan(
            Long loanId, LoanRequestDTO requestDTO) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        boolean numberExists = loanRepository.existsByLoanAccountNumber(
                requestDTO.getLoanAccountNumber());

        if (numberExists && !loan.getLoanAccountNumber()
                .equals(requestDTO.getLoanAccountNumber())) {
            throw new DuplicateResourceException(
                    "Loan account number already exists");
        }

        mapRequestToEntity(requestDTO, loan);

        return mapEntityToResponse(loanRepository.save(loan));
    }

    @Override
    public void deleteLoan(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        loanRepository.delete(loan);
    }

    private void mapRequestToEntity(
            LoanRequestDTO requestDTO, Loan loan) {

        LoanApplication application = applicationRepository
                .findById(requestDTO.getApplicationId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan application not found"));

        Customer customer = customerRepository
                .findById(requestDTO.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Branch branch = branchRepository
                .findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        if (loanRepository.findByLoanApplicationApplicationId(
                requestDTO.getApplicationId())
                .filter(existing -> !existing.getLoanId()
                        .equals(loan.getLoanId()))
                .isPresent()) {
            throw new DuplicateResourceException(
                    "A loan already exists for this application");
        }

        loan.setLoanAccountNumber(requestDTO.getLoanAccountNumber());
        loan.setPrincipalAmount(requestDTO.getPrincipalAmount());
        loan.setInterestRate(requestDTO.getInterestRate());
        loan.setTenureMonths(requestDTO.getTenureMonths());
        loan.setMonthlyEmi(requestDTO.getMonthlyEmi());
        loan.setOutstandingAmount(requestDTO.getOutstandingAmount());
        loan.setDisbursementDate(requestDTO.getDisbursementDate());
        loan.setLoanStatus(requestDTO.getLoanStatus());

        loan.setLoanApplication(application);
        loan.setCustomer(customer);
        loan.setBranch(branch);
    }

    private LoanResponseDTO mapEntityToResponse(Loan loan) {

        LoanResponseDTO response = new LoanResponseDTO();

        response.setLoanId(loan.getLoanId());
        response.setLoanAccountNumber(loan.getLoanAccountNumber());
        response.setPrincipalAmount(loan.getPrincipalAmount());
        response.setInterestRate(loan.getInterestRate());
        response.setTenureMonths(loan.getTenureMonths());
        response.setMonthlyEmi(loan.getMonthlyEmi());
        response.setOutstandingAmount(loan.getOutstandingAmount());
        response.setDisbursementDate(loan.getDisbursementDate());
        response.setLoanStatus(loan.getLoanStatus());

        response.setApplicationId(
                loan.getLoanApplication().getApplicationId());
        response.setApplicationNumber(
                loan.getLoanApplication().getApplicationNumber());

        response.setCustomerId(loan.getCustomer().getCustomerId());
        response.setCustomerName(loan.getCustomer().getFullName());

        response.setBranchId(loan.getBranch().getBranchId());
        response.setBranchName(loan.getBranch().getBranchName());

        response.setCreatedAt(loan.getCreatedAt());

        return response;
    }
}
