package com.thecodehorizons.dtodemo.service;

import com.thecodehorizons.dtodemo.dto.CustomerRequestDto;
import com.thecodehorizons.dtodemo.dto.CustomerResponseDto;

/**
 * Service contract for customer operations.
 */
public interface CustomerService {

    /**
     * Adds a new customer using the provided request DTO.
     *
     * @param customerRequestDto the customer request payload
     * @return the created customer response DTO
     */
    CustomerResponseDto addCustomer(CustomerRequestDto customerRequestDto);

}
