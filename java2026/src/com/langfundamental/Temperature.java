package com.langfundamental;

public class Temperature {
	double cel;
	double fah;
	double cel2;
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Temperature t1 = new Temperature();
		t1.cel=33;
		t1.fah=((t1.cel*9/5)+32);
		t1.cel2=((t1.fah-32)*5/9);
		System.out.println("********************");
		System.out.println("fah = "+ ((t1.cel*9/5)+32));
		System.out.println("cel = "+ ((t1.fah-32)*5/9));
	}
}
