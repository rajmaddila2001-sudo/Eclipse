package com.operators;

public class Practice2 {
	static String serviceprovider = "bsnl";
	long number;
	double balance;
	double minus = 200;
	double deduct;

	public static void main(String[] args) {
		System.out.println(" main method started");
		Practice2 p = new Practice2();
		p.number = 7702295035L;
		p.balance = 3699;
		p.deduct = p.balance - p.minus;
		p.show();
		Practice2 p1 = new Practice2();
		p1.show();
	}

	void show() {
		System.out.println("serviceprovider : " + serviceprovider);
		System.out.println("phone number : " + number);
		System.out.println("balance: " + balance);
		System.out.println("deduct amount per call : " + minus);
		System.out.println("remaining balnce after dedcution : " + deduct + "\n");

	}

}
