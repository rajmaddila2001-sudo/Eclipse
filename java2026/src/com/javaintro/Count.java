package com.javaintro;

public class Count {
	static int count;
	{
		count++;
	}
	public static void main(String[] args) {
		Count a =new Count();
		Count b =new Count();
		Count c =new Count();
		System.out.println(count++);
		
	}

}
