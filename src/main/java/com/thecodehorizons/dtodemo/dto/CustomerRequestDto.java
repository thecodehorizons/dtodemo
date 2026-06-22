package com.thecodehorizons.dtodemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data transfer object for creating or updating a customer.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequestDto {

    /** The customer's first name. */
    private String firstName;

    /** The customer's last name. */
    private String lastName;

    /** The customer's password in plain text before encoding. */
    private String password;

    /** The customer's email address. */
    private String email;

}
