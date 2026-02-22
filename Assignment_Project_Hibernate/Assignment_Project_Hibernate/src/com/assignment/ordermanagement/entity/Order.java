package com.assignment.ordermanagement.entity;

import java.sql.Timestamp;

import lombok.Data;

@Data

public class Order {
	private long orderId;

	private Timestamp orderDate;

	private String orderType;
	private Product product;
	private int quantity;

}