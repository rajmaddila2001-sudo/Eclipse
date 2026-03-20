package com.operators;

import java.util.Scanner;

public class Evenoddbitwise {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number ");
		
		int x = sc.nextInt();
		if ((x&1)==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
		sc.close();
	}

}
