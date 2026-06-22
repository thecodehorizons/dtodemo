package com.thecodehorizons.dtodemo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data transfer object returned after a customer is created or retrieved.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDto {

    /** The generated customer identifier. */
    private Long id;

    /** The customer's full name, typically first name + last name. */
    private String fullName;

    /** The customer's email address. */
    private String email;

}
