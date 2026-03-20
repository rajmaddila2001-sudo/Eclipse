package com.langfundamental;

public class Money {

		public static void main(String[] args) {
			int num = 6657;
			int num1 = (num % 1000);
			int num4 = num / 1000;
			System.out.println("number of 1000 = " + num4);
			System.out.println(num1);
			int num2 = (num1 % 100);

			int num5 = num1 / 100;
			System.out.println("number of 100 = "+num5);

			System.out.println(num2);
			int num3 = (num2 % 10);
			int num6 = num2 / 10;
			System.out.println("number of 10 = " + num6);
			System.out.println("number of 1 = " + num3);

		}

	}