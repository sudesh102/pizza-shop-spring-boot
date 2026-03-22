package com.sudesh.pizzashop.web;

import com.sudesh.pizzashop.service.PizzaMenuService;
import com.sudesh.pizzashop.web.dto.PizzaResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final PizzaMenuService pizzaMenuService;

    public MenuController(PizzaMenuService pizzaMenuService) {
        this.pizzaMenuService = pizzaMenuService;
    }

    @GetMapping
    public List<PizzaResponse> getMenu() {
        return pizzaMenuService.getAllPizzas();
    }
}
