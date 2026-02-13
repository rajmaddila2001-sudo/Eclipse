package com.javaintro;

public class Call {
	static {
		method1();
	}
static void method1(){
		System.out.println("method1");
		Call t = new Call();
		t.method2();
	}

	public static void main (String[]args) {
		System.out.println("Main method");
	}
	void method2() {
		System.out.println("method2");
	}
	
	}