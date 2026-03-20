package com.langfundamental;

import java.util.Scanner;

public class Area {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);

		System.out.println("enter radius: ");
		double radius = sc.nextDouble();
		double area = Aoc(radius);
		System.out.println(area);

		System.out.println("enter side: ");
		float side = sc.nextFloat();
		float s_area = Aos(side);
		System.out.println(s_area);

		System.out.println("enter length : ");
		long length = sc.nextLong();
		System.out.println("enter breadth : ");
		long breadth = sc.nextLong();
		long r_area = Aor(length, breadth);
		System.out.println(Aor(length, breadth));
		
		System.out.println("enter base: ");
		double base = sc.nextDouble();
		System.out.println("enter height : ");
		double height = sc.nextDouble();
		double t_area= Aot(base,height);
		System.out.println(t_area);
		}

	static double Aoc(double r) {
		double area = Math.PI * r * r;
		return area;
	}

	static float Aos(float s) {
		float s_area = s * s;
		return s_area;
	}

	static long Aor(long l, long b) {
		long r_area = l * b;
		return r_area;
	}
	static double Aot(double b, double h) {
		double t_area = 0.5*b*h;
		return t_area;
	}
}
