package com.thecodehorizons.dtodemo.mapper;

import com.thecodehorizons.dtodemo.dto.CustomerRequestDto;
import com.thecodehorizons.dtodemo.dto.CustomerResponseDto;
import com.thecodehorizons.dtodemo.entity.Customer;

/**
 * Utility class for converting between customer DTOs and the customer entity.
 */
public class CustomerMapper {

    /**
     * Maps a {@link CustomerRequestDto} to a {@link Customer} entity.
     *
     * @param customerRequestDto the request DTO containing customer input data
     * @return a new Customer entity with values copied from the DTO
     */
    public static Customer mapToCustomer(CustomerRequestDto customerRequestDto) {
        return Customer.builder()
                .firstName(customerRequestDto.getFirstName())
                .lastName(customerRequestDto.getLastName())
                .password(customerRequestDto.getPassword())
                .email(customerRequestDto.getEmail())
                .build();
    }

    /**
     * Maps a {@link Customer} entity to a {@link CustomerResponseDto}.
     *
     * @param customer the customer entity to convert
     * @return a response DTO representing the saved customer
     */
    public static CustomerResponseDto mapToCustomerResponseDto(Customer customer) {
        return CustomerResponseDto.builder()
                .id(customer.getId())
                .email(customer.getEmail())
                .fullName(customer.getFirstName() + " " + customer.getLastName())
                .build();
    }

}
