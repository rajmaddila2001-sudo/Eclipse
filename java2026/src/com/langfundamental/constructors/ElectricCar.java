package com.langfundamental.constructors;

class Vehicle {
	String brand;

	Vehicle(String brand) {
		this.brand = brand;
		System.out.println("no-arg construcctor called");
	}

}

class Car extends Vehicle {
	String name;
	String model;
	double price;

	Car(String brand, String name, String model, double price) {
		super(brand);
		this.name = name;
		this.model = model;
		this.price = price;
	}
}

public class ElectricCar extends Car {
	String capacity;

	ElectricCar(String capacity, String brand, String model, double price) {
		super(brand, "hgf", model, price);
		this.capacity = capacity;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		ElectricCar e = new ElectricCar("30000watts", "Tesla", "Xs", 200000);
		System.out.println("Main method ended");
		e.show();
	}

	void show() {
		System.out.println(brand);
		System.out.println(model);
		System.out.println(capacity);
		System.out.println(name);
		System.out.println(price);

	}

}
