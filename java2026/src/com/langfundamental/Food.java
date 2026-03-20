package com.langfundamental;

public class Food {
	static double ItemTotal;
	static double gst;
	static double totalGst = ItemTotal * gst;

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println(ItemTotal);
	}

	static double calculateItemTotal(double price, int quantity) {
		double ItemTotal;
		ItemTotal = price * quantity;
		return ItemTotal;

	}

	static double gst(double amount) {
		double gst;
		gst = 5 / 100;
		

	}
}
