package com.thecodehorizons.dtodemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thecodehorizons.dtodemo.entity.Customer;

/**
 * Repository for accessing {@link Customer} entities.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
