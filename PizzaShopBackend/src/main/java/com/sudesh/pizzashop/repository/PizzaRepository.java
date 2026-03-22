package com.sudesh.pizzashop.repository;

import com.sudesh.pizzashop.entity.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PizzaRepository extends JpaRepository<Pizza, Integer> {

    @Query("SELECT p FROM Pizza p JOIN PizzaOrder o ON p.mid = o.mid WHERE o.cid = :cid")
    List<Pizza> findPizzaHistoryByCustomerId(@Param("cid") Integer cid);
}
