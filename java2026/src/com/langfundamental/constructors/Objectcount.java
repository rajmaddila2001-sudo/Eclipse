package com.langfundamental.constructors;

public class Objectcount {

	static int count;
	
	Objectcount(){
		System.out.println("constructor called");
		count++;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Objectcount obj = new Objectcount();
		System.out.println(obj);
		Objectcount obj1 = new Objectcount();
		System.out.println(obj1);
		Objectcount obj2 = new Objectcount();
		System.out.println(obj2);
		System.out.println(count);
		
	

		System.out.println("main method ended");

	}
	

}
