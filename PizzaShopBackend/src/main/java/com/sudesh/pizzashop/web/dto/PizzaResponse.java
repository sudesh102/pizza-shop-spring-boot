package com.sudesh.pizzashop.web.dto;

public class PizzaResponse {

    private Integer mid;
    private String name;
    private String description;
    private double price;

    public PizzaResponse() {
    }

    public PizzaResponse(Integer mid, String name, String description, double price) {
        this.mid = mid;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public Integer getMid() {
        return mid;
    }

    public void setMid(Integer mid) {
        this.mid = mid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
