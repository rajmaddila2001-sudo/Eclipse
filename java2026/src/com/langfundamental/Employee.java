package com.langfundamental;

public class Employee {
	int eid;
	String emp_Name;
	double emp_Sal;
	double bonus;
	double total;

	public static void main(String[] args) {
		hello();
	}
	static void hello(){
		Employee e = new Employee();
		e.eid = 2334244;
		e.emp_Name = "Bharath";
		e.emp_Sal = 150000;
		e.bonus= e.emp_Sal*20/100;
		e.total = e.emp_Sal+ e.bonus;
		
		System.out.println("Emp_id =" + e.eid);
		System.out.println("Emp_Name =" + e.emp_Name);
		System.out.println("Emp_sal =" + e.emp_Sal);
		System.out.println("Bonus = "+ e.bonus);
		System.out.println("Bonus = "+ e.total);
		
		
	}
}
