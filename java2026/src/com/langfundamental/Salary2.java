package com.langfundamental;

public class Salary2 {
	String employee;
	Double salary;
	Double pf;
	Double da;
	Double GST;
	Double anualsalary;
	{
		employee = "Bharath";
		salary = 500000.00;
		anualsalary = salary*12;
		pf = salary * 8 / 100;
		da = salary * 3 / 100;
		GST = anualsalary * 35 / 100;
		salary = salary + da;
		anualsalary = anualsalary-GST; 
		// System.out.println("employee name = "+ employee);
		// System.out.println("salary = " + salary);

	}

	public static void main(String[] args) {
		Salary2 s = new Salary2();
	}

	{
		System.out.println("employee name = " + employee);
		System.out.println("salary = " + salary);
		System.out.println("pf = " + pf);
		System.out.println("da = " + da);
		System.out.println("Tax = " + GST);
		System.out.println("anual salary ="+ anualsalary);
	}

}
