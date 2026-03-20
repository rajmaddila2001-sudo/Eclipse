package com.langfundamental.constructors;

class Vehicle1 {
	Vehicle1() {
		System.out.println(" Vechile created");

	}
	void start () {
		System.out.println("Vechile starting");
	}
}

class Car1 extends Vehicle1{
	Car1() {
		super();
		System.out.println(" car created ");
	}
	void start() {
		System.out.println("Car starting");
		super.start();
	}
}

public class AllFundamentals {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Car1 c = new Car1 ();
		c.start();
		System.out.println("main method ended");
	}

}
