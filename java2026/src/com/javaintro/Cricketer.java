package com.javaintro;

public class Cricketer {
	static String board;

	String name;
	int jersy;
	int age;
	int highestscore;

	public static void main(String[] args) {
		board = "BCCI";
		Cricketer m = new Cricketer();
		m.name = "Dhoni";
		m.jersy = 7;
		m.age = 45;
		m.highestscore = 400;
		System.out.println("*****Cricketer1*****");
		System.out.println("board = " + board);
		System.out.println("Name = " + m.name);
		System.out.println("jersy = " + m.jersy);
		System.out.println("Age = " + m.age);
		System.out.println("Highestscore = " + m.highestscore);
		
		Cricketer k = new Cricketer();
		k.name = "kholi";
		k.jersy = 18;
		k.age = 40;
		k.highestscore = 200;
		
		System.out.println("*****Cricketer2*****");
		System.out.println("board = " + board);
		System.out.println("Name = " + k.name);
		System.out.println("jersy = " + k.jersy);
		System.out.println("Age = " + k.age);
		System.out.println("Highestscore = " + k.highestscore);
		
		Cricketer h = new Cricketer();
		h.name = "hardik";
		h.jersy = 20;
		h.age = 39;
		h.highestscore = 200;
		System.out.println("*****Cricketer3*****");
		System.out.println("board = " + board);
		System.out.println("Name = " + h.name);
		System.out.println("jersy = " + h.jersy);
		System.out.println("Age = " + h.age);
		System.out.println("Highestscore = " + h.highestscore);

	}
}
