package com.training.spring;

import lombok.Data;

@Data
public class Car {

	private String make;
	private String model;
	private int year;

//	public Car(int year, String model, String make) {
//		super();
//		this.year = year;
//		this.model = model;
//		this.make = make;
//	}
	
	public String getCarDetails() {
		return "Model :- "+ this.model + " Make :- "+this.make + " Year :- "+ this.year;
	}

}
