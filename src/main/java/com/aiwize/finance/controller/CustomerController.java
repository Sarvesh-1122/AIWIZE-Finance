
package com.aiwize.finance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aiwize.finance.dto.request.CustomerRequestDTO;
import com.aiwize.finance.dto.response.CustomerResponseDTO;
import com.aiwize.finance.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    // Constructor Injection
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Create Customer
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer(
            @Valid @RequestBody CustomerRequestDTO requestDTO) {

        CustomerResponseDTO response =
                customerService.createCustomer(requestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Customers
    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {

        List<CustomerResponseDTO> customers =
                customerService.getAllCustomers();

        return ResponseEntity.ok(customers);
    }

    // Get Customer By ID
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(
            @PathVariable Long customerId) {

        CustomerResponseDTO response =
                customerService.getCustomerById(customerId);

        return ResponseEntity.ok(response);
    }

    // Update Customer
    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerRequestDTO requestDTO) {

        CustomerResponseDTO response =
                customerService.updateCustomer(customerId, requestDTO);

        return ResponseEntity.ok(response);
    }

    // Delete Customer
    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable Long customerId) {

        customerService.deleteCustomer(customerId);

        return ResponseEntity.ok("Customer deleted successfully");
    }
}
