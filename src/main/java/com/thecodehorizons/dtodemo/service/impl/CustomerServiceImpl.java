package com.thecodehorizons.dtodemo.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.thecodehorizons.dtodemo.dto.CustomerRequestDto;
import com.thecodehorizons.dtodemo.dto.CustomerResponseDto;
import com.thecodehorizons.dtodemo.entity.Customer;
import com.thecodehorizons.dtodemo.mapper.CustomerMapper;
import com.thecodehorizons.dtodemo.repository.CustomerRepository;
import com.thecodehorizons.dtodemo.service.CustomerService;

import lombok.AllArgsConstructor;

/**
 * Service implementation for customer operations.
 */
@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    /** Repository for customer persistence. */
    private final CustomerRepository customerRepository;

    /** Password encoder used to hash customer passwords. */
    private final PasswordEncoder passwordEncoder;

    /**
     * Creates and saves a new customer, encoding the password before persistence.
     *
     * @param customerRequestDto the customer request details
     * @return the saved customer response DTO
     */
    @Override
    public CustomerResponseDto addCustomer(CustomerRequestDto customerRequestDto) {

        Customer customerRequest = CustomerMapper.mapToCustomer(customerRequestDto);

        String secureHashPassword = passwordEncoder.encode(customerRequest.getPassword());
        customerRequest.setPassword(secureHashPassword);

        Customer savedCustomer = customerRepository.save(customerRequest);

        return CustomerMapper.mapToCustomerResponseDto(savedCustomer);

    }

}
