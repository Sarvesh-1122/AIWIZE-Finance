
package com.aiwize.finance.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aiwize.finance.dto.request.CustomerRequestDTO;
import com.aiwize.finance.dto.response.CustomerResponseDTO;
import com.aiwize.finance.entity.Branch;
import com.aiwize.finance.entity.Customer;
import com.aiwize.finance.exception.DuplicateResourceException;
import com.aiwize.finance.exception.ResourceNotFoundException;
import com.aiwize.finance.repository.BranchRepository;
import com.aiwize.finance.repository.CustomerRepository;
import com.aiwize.finance.service.CustomerService;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;

    public CustomerServiceImpl(
            CustomerRepository customerRepository,
            BranchRepository branchRepository) {

        this.customerRepository = customerRepository;
        this.branchRepository = branchRepository;
    }

    // Create Customer
    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {

        if (customerRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (customerRepository.existsByPhone(requestDTO.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        if (customerRepository.existsByPanNumber(requestDTO.getPanNumber())) {
            throw new DuplicateResourceException("PAN number already exists");
        }

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + requestDTO.getBranchId()));

        Customer customer = new Customer();

        customer.setFullName(requestDTO.getFullName());
        customer.setEmail(requestDTO.getEmail());
        customer.setPhone(requestDTO.getPhone());
        customer.setDateOfBirth(requestDTO.getDateOfBirth());
        customer.setGender(requestDTO.getGender());
        customer.setPanNumber(requestDTO.getPanNumber());
        customer.setAddress(requestDTO.getAddress());
        customer.setCity(requestDTO.getCity());
        customer.setState(requestDTO.getState());
        customer.setPincode(requestDTO.getPincode());
        customer.setBranch(branch);

        Customer savedCustomer = customerRepository.save(customer);

        return convertToResponseDTO(savedCustomer);
    }

    // Get All Customers
    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get Customer By ID
    @Override
    @Transactional(readOnly = true)
    public CustomerResponseDTO getCustomerById(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + customerId));

        return convertToResponseDTO(customer);
    }

    // Update Customer
    @Override
    public CustomerResponseDTO updateCustomer(
            Long customerId, CustomerRequestDTO requestDTO) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + customerId));

        if (customerRepository.existsByEmail(requestDTO.getEmail())
                && !customer.getEmail().equals(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (customerRepository.existsByPhone(requestDTO.getPhone())
                && !customer.getPhone().equals(requestDTO.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        if (customerRepository.existsByPanNumber(requestDTO.getPanNumber())
                && !customer.getPanNumber().equals(requestDTO.getPanNumber())) {
            throw new DuplicateResourceException("PAN number already exists");
        }

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Branch not found with ID: " + requestDTO.getBranchId()));

        customer.setFullName(requestDTO.getFullName());
        customer.setEmail(requestDTO.getEmail());
        customer.setPhone(requestDTO.getPhone());
        customer.setDateOfBirth(requestDTO.getDateOfBirth());
        customer.setGender(requestDTO.getGender());
        customer.setPanNumber(requestDTO.getPanNumber());
        customer.setAddress(requestDTO.getAddress());
        customer.setCity(requestDTO.getCity());
        customer.setState(requestDTO.getState());
        customer.setPincode(requestDTO.getPincode());
        customer.setBranch(branch);

        Customer updatedCustomer = customerRepository.save(customer);

        return convertToResponseDTO(updatedCustomer);
    }

    // Delete Customer
    @Override
    public void deleteCustomer(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + customerId));

        customerRepository.delete(customer);
    }

    // Entity to Response DTO Conversion
    private CustomerResponseDTO convertToResponseDTO(Customer customer) {

        CustomerResponseDTO responseDTO = new CustomerResponseDTO();

        responseDTO.setCustomerId(customer.getCustomerId());
        responseDTO.setFullName(customer.getFullName());
        responseDTO.setEmail(customer.getEmail());
        responseDTO.setPhone(customer.getPhone());
        responseDTO.setDateOfBirth(customer.getDateOfBirth());
        responseDTO.setGender(customer.getGender());
        responseDTO.setPanNumber(customer.getPanNumber());
        responseDTO.setAddress(customer.getAddress());
        responseDTO.setCity(customer.getCity());
        responseDTO.setState(customer.getState());
        responseDTO.setPincode(customer.getPincode());
        responseDTO.setCreatedAt(customer.getCreatedAt());

        if (customer.getBranch() != null) {
            responseDTO.setBranchId(customer.getBranch().getBranchId());
            responseDTO.setBranchName(customer.getBranch().getBranchName());
        }

        return responseDTO;
    }
}
