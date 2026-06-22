package com.thecodehorizons.dtodemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thecodehorizons.dtodemo.dto.CustomerRequestDto;
import com.thecodehorizons.dtodemo.dto.CustomerResponseDto;
import com.thecodehorizons.dtodemo.service.CustomerService;

import lombok.AllArgsConstructor;

/**
 * REST controller for customer-related endpoints.
 */
@RestController
@RequestMapping("/api/customers")
@AllArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    /**
     * Creates a new customer from the provided request payload.
     *
     * @param customerRequestDto the customer data to save
     * @return a response containing the saved customer details
     */
    @PostMapping("/")
    public ResponseEntity<CustomerResponseDto> addCustomer(@RequestBody CustomerRequestDto customerRequestDto) {
        return ResponseEntity.ok(customerService.addCustomer(customerRequestDto));
    }
}
