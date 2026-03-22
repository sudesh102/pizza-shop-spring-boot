package com.sudesh.pizzashop.repository;

import com.sudesh.pizzashop.entity.PizzaOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaOrderRepository extends JpaRepository<PizzaOrder, Integer> {
}
