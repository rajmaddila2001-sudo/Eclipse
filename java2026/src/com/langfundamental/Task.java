package com.langfundamental;

public class Task {
	

	public static void main(String[] args) {
		System.out.println("main method started");
		First(10, 15);
		
	}

	static void First(int a, int b) {
		int c = a+b;
		System.out.println("addittion of 2 number = " + (a + b));
		second(c,15);
	}

	static void second(int c, int d) {
		Task  t = new Task();
		int e = c + d;
		System.out.println("addittion of 2 number = " + (c + d));
		t.third(e,25);
		

	}
	void third (int e, int f ) {
		int g = e+f;
		System.out.println("addittion of 2 number = " + (e + f));
		fourth(g,20);
		
	}
	void fourth (int g,int h) {
		int i = g+h;
		System.out.println("addittion of 2 number = " + i);
	}
}
