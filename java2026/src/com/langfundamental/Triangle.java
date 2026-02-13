package com.langfundamental;

public class Triangle {
	double b;
	double h;
	double area;

	public static void main(String[] args) {
		Triangle t = new Triangle();
		t.b = 20;
		t.h = 30;
		t.area = 0.5 * t.h * t.b;
		System.out.println("method started!");
		System.out.println("Area =" + t.area);
	}

}
