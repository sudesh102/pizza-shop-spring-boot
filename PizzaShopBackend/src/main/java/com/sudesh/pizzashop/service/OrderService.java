package com.sudesh.pizzashop.service;

import com.sudesh.pizzashop.entity.PizzaOrder;
import com.sudesh.pizzashop.repository.CustomerRepository;
import com.sudesh.pizzashop.repository.PizzaOrderRepository;
import com.sudesh.pizzashop.repository.PizzaRepository;
import com.sudesh.pizzashop.web.dto.PlaceOrderRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final PizzaOrderRepository pizzaOrderRepository;
    private final CustomerRepository customerRepository;
    private final PizzaRepository pizzaRepository;

    public OrderService(
            PizzaOrderRepository pizzaOrderRepository,
            CustomerRepository customerRepository,
            PizzaRepository pizzaRepository) {
        this.pizzaOrderRepository = pizzaOrderRepository;
        this.customerRepository = customerRepository;
        this.pizzaRepository = pizzaRepository;
    }

    @Transactional
    public void placeOrder(PlaceOrderRequest request) {
        if (!customerRepository.existsById(request.getCid())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        if (!pizzaRepository.existsById(request.getMid())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Menu item not found");
        }
        pizzaOrderRepository.save(new PizzaOrder(request.getCid(), request.getMid()));
    }
}
