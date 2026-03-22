package com.sudesh.pizzashop.service;

import com.sudesh.pizzashop.entity.Customer;
import com.sudesh.pizzashop.repository.CustomerRepository;
import com.sudesh.pizzashop.web.dto.CustomerResponse;
import com.sudesh.pizzashop.web.dto.LoginRequest;
import com.sudesh.pizzashop.web.dto.RegisterRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse register(RegisterRequest request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        Customer c = new Customer();
        c.setName(request.getName());
        c.setEmail(request.getEmail());
        c.setPassword(request.getPassword());
        c.setMobile(request.getMobile());
        Customer saved = customerRepository.save(c);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public CustomerResponse login(LoginRequest request) {
        Customer customer = customerRepository
                .findByEmailAndPassword(request.getEmail(), request.getPassword())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        return toResponse(customer);
    }

    private static CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(c.getCid(), c.getName(), c.getEmail(), c.getMobile());
    }
}
