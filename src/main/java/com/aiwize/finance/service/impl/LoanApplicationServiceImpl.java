
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.LoanApplicationRequestDTO;
import com.aiwize.finance.dto.response.LoanApplicationResponseDTO;
import com.aiwize.finance.entity.Branch;
import com.aiwize.finance.entity.CreditPolicy;
import com.aiwize.finance.entity.Customer;
import com.aiwize.finance.entity.Employee;
import com.aiwize.finance.entity.LoanApplication;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.BranchRepository;
import com.aiwize.finance.repository.CreditPolicyRepository;
import com.aiwize.finance.repository.CustomerRepository;
import com.aiwize.finance.repository.EmployeeRepository;
import com.aiwize.finance.repository.LoanApplicationRepository;
import com.aiwize.finance.service.LoanApplicationService;

@Service
@Transactional
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final LoanApplicationRepository applicationRepository;
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;
    private final EmployeeRepository employeeRepository;
    private final CreditPolicyRepository policyRepository;

    public LoanApplicationServiceImpl(
            LoanApplicationRepository applicationRepository,
            CustomerRepository customerRepository,
            BranchRepository branchRepository,
            EmployeeRepository employeeRepository,
            CreditPolicyRepository policyRepository) {

        this.applicationRepository = applicationRepository;
        this.customerRepository = customerRepository;
        this.branchRepository = branchRepository;
        this.employeeRepository = employeeRepository;
        this.policyRepository = policyRepository;
    }

    // Create Loan Application
    @Override
    public LoanApplicationResponseDTO createLoanApplication(
            LoanApplicationRequestDTO requestDTO) {

        if (applicationRepository.existsByApplicationNumber(
                requestDTO.getApplicationNumber())) {
            throw new DuplicateResourceException(
                    "Application number already exists");
        }

        LoanApplication application = new LoanApplication();

        mapRequestToEntity(requestDTO, application);

        LoanApplication savedApplication =
                applicationRepository.save(application);

        return mapEntityToResponse(savedApplication);
    }

    // Get All Loan Applications
    @Override
    @Transactional(readOnly = true)
    public List<LoanApplicationResponseDTO> getAllLoanApplications() {

        return applicationRepository.findAll()
                .stream()
                .map(this::mapEntityToResponse)
                .collect(Collectors.toList());
    }

    // Get Loan Application By ID
    @Override
    @Transactional(readOnly = true)
    public LoanApplicationResponseDTO getLoanApplicationById(
            Long applicationId) {

        LoanApplication application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan application not found with ID: " + applicationId));

        return mapEntityToResponse(application);
    }

    // Update Loan Application
    @Override
    public LoanApplicationResponseDTO updateLoanApplication(
            Long applicationId,
            LoanApplicationRequestDTO requestDTO) {

        LoanApplication application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan application not found with ID: " + applicationId));

        boolean numberExists = applicationRepository.existsByApplicationNumber(
                requestDTO.getApplicationNumber());

        if (numberExists && !application.getApplicationNumber()
                .equals(requestDTO.getApplicationNumber())) {

            throw new DuplicateResourceException(
                    "Application number already exists");
        }

        mapRequestToEntity(requestDTO, application);

        LoanApplication updatedApplication =
                applicationRepository.save(application);

        return mapEntityToResponse(updatedApplication);
    }

    // Delete Loan Application
    @Override
    public void deleteLoanApplication(Long applicationId) {

        LoanApplication application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan application not found with ID: " + applicationId));

        applicationRepository.delete(application);
    }

    // Map Request DTO To Entity
    private void mapRequestToEntity(
            LoanApplicationRequestDTO requestDTO,
            LoanApplication application) {

        Customer customer = customerRepository
                .findById(requestDTO.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Branch branch = branchRepository
                .findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        CreditPolicy policy = policyRepository
                .findById(requestDTO.getPolicyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Credit policy not found"));

        Employee employee = null;

        if (requestDTO.getAssignedEmployeeId() != null) {
            employee = employeeRepository
                    .findById(requestDTO.getAssignedEmployeeId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Employee not found"));
        }

        application.setApplicationNumber(requestDTO.getApplicationNumber());
        application.setRequestedAmount(requestDTO.getRequestedAmount());
        application.setLoanPurpose(requestDTO.getLoanPurpose());
        application.setRequestedTenureMonths(
                requestDTO.getRequestedTenureMonths());
        application.setApplicationDate(requestDTO.getApplicationDate());
        application.setApplicationStatus(requestDTO.getApplicationStatus());
        application.setRemarks(requestDTO.getRemarks());

        application.setCustomer(customer);
        application.setBranch(branch);
        application.setAssignedEmployee(employee);
        application.setCreditPolicy(policy);
    }

    // Map Entity To Response DTO
    private LoanApplicationResponseDTO mapEntityToResponse(
            LoanApplication application) {

        LoanApplicationResponseDTO response =
                new LoanApplicationResponseDTO();

        response.setApplicationId(application.getApplicationId());
        response.setApplicationNumber(application.getApplicationNumber());
        response.setRequestedAmount(application.getRequestedAmount());
        response.setLoanPurpose(application.getLoanPurpose());
        response.setRequestedTenureMonths(
                application.getRequestedTenureMonths());
        response.setApplicationDate(application.getApplicationDate());
        response.setApplicationStatus(application.getApplicationStatus());
        response.setRemarks(application.getRemarks());

        response.setCustomerId(
                application.getCustomer().getCustomerId());
        response.setCustomerName(
                application.getCustomer().getFullName());

        response.setBranchId(
                application.getBranch().getBranchId());
        response.setBranchName(
                application.getBranch().getBranchName());

        if (application.getAssignedEmployee() != null) {
            response.setAssignedEmployeeId(
                    application.getAssignedEmployee().getEmployeeId());
            response.setAssignedEmployeeName(
                    application.getAssignedEmployee().getFullName());
        }

        response.setPolicyId(
                application.getCreditPolicy().getPolicyId());
        response.setPolicyName(
                application.getCreditPolicy().getPolicyName());

        response.setCreatedAt(application.getCreatedAt());

        return response;
    }
}
