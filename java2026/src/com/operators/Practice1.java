package com.operators;

public class Practice1 {

	public static void main(String[] args) {
		int x = 0;
		int result = x++ + ++x - ++x + --x - x-- + x++ + ++x;
		System.out.println("value of x : "+ x);
		System.out.println("value of result : "+ result);

	}

}
