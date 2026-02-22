package com.assignment.ordermanagement.entity;

import java.util.Set;

import lombok.Data;

@Data
public class Product {
    private long prodId;
    private String prodName;
    private String ProdDesc;
    private double price;
    private Set<Order> orders;
    private int stock;


}