package com.jcore.digitalbank.repositories;

import com.jcore.digitalbank.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
