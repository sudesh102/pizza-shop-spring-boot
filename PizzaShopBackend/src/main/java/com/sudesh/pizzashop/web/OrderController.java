package com.sudesh.pizzashop.web;

import com.sudesh.pizzashop.service.OrderService;
import com.sudesh.pizzashop.service.PizzaMenuService;
import com.sudesh.pizzashop.web.dto.PizzaResponse;
import com.sudesh.pizzashop.web.dto.PlaceOrderRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final PizzaMenuService pizzaMenuService;

    public OrderController(OrderService orderService, PizzaMenuService pizzaMenuService) {
        this.orderService = orderService;
        this.pizzaMenuService = pizzaMenuService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void placeOrder(@Valid @RequestBody PlaceOrderRequest request) {
        orderService.placeOrder(request);
    }

    @GetMapping("/history/{customerId}")
    public List<PizzaResponse> orderHistory(@PathVariable("customerId") Integer customerId) {
        return pizzaMenuService.getOrderHistory(customerId);
    }
}
