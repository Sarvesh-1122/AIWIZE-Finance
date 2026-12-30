
package com.aiwize.finance.service;

import java.util.List;

import com.aiwize.finance.dto.request.CustomerRequestDTO;
import com.aiwize.finance.dto.response.CustomerResponseDTO;

public interface CustomerService {

    // Create Customer
    CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO);

    // Get All Customers
    List<CustomerResponseDTO> getAllCustomers();

    // Get Customer By ID
    CustomerResponseDTO getCustomerById(Long customerId);

    // Update Customer
    CustomerResponseDTO updateCustomer(
            Long customerId, CustomerRequestDTO requestDTO);

    // Delete Customer
    void deleteCustomer(Long customerId);
}
