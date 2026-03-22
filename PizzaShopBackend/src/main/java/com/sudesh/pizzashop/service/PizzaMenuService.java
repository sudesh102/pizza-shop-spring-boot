package com.sudesh.pizzashop.service;

import com.sudesh.pizzashop.entity.Pizza;
import com.sudesh.pizzashop.repository.PizzaRepository;
import com.sudesh.pizzashop.web.dto.PizzaResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PizzaMenuService {

    private final PizzaRepository pizzaRepository;

    public PizzaMenuService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    @Transactional(readOnly = true)
    public List<PizzaResponse> getAllPizzas() {
        return pizzaRepository.findAll().stream().map(PizzaMenuService::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PizzaResponse> getOrderHistory(Integer customerId) {
        return pizzaRepository.findPizzaHistoryByCustomerId(customerId).stream()
                .map(PizzaMenuService::toResponse)
                .collect(Collectors.toList());
    }

    private static PizzaResponse toResponse(Pizza p) {
        return new PizzaResponse(p.getMid(), p.getName(), p.getDescription(), p.getPrice());
    }
}
