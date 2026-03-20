package com.langfundamental.constructors;

public class Rentals {
	static double total;
	static double tripcost;
	
	
	
	 int insurance() {
		 return 500;
	 }
	double perday (){
		return 1000;
    }
	String companyname(){
		return "Welcome to Zoomcar";
    }
	double numberofdays() {
		return 10;
	}

	public static void main(String[] args) {
		Rentals r = new Rentals();
		double num = r.perday();
		String name = r.companyname();
		double days = r.numberofdays();
		int ins = r.insurance();
		double total = num*days;
		double tripcost = total + ins;
		
		 System.out.println("Company name  : " + name);
		 System.out.println("price per day  : " + num);
		 System.out.println("number of day  : " + days);
		 System.out.println("insurance  : " + ins);
		 System.out.println("total amount: "+ total);
		 System.out.println("total trip amount: "+ tripcost);


		
	}

}
