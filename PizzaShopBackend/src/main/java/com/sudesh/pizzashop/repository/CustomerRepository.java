package com.sudesh.pizzashop.repository;

import com.sudesh.pizzashop.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    Optional<Customer> findByEmailAndPassword(String email, String password);

    boolean existsByEmail(String email);
}
