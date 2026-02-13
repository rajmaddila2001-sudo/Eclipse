package com.javaintro;

public class Account {
		static int account= 13223240;
		{
			account++;
		}
		String username;
		String phonenumber;
		int balance;
	public static void main(String[] args) {
		Account a = new Account();
		a.username = "bharath";
		a.phonenumber= "7739854465";
		a.balance = 200000000;	
		System.out.println("**********");
		System.out.println("username = " + a.username);
		System.out.println("phonenumber = " + a.phonenumber);
		System.out.println("balance = " + a.balance);
		System.out.println("account="+ account);
		Account b = new Account();
		b.username = "Tilak";
		b.phonenumber= "7739857855";
		b.balance = 1000000000;	
		System.out.println("**********");
		System.out.println("username = " + b.username);
		System.out.println("phonenumber = " + b.phonenumber);
		System.out.println("balance = " + b.balance);
		System.out.println("account="+ account);
		
}
}
