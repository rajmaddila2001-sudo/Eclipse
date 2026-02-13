package com.javaintro;

public class Student {
	int a ;
	int b;
	public static void main(String[] args) {
Student calculater = new Student();
calculater.a = 10;
calculater.b =20;
System.out.println("addition = "+(calculater.a + calculater.b));
System.out.println("substraction = "+(calculater.a - calculater.b));
System.out.println("multiply = "+(calculater.a * calculater.b));
System.out.println("division = "+(calculater.a / calculater.b));
	}
}
