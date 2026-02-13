package com.langfundamental;

public class Student_info {
	String student_name;
	static int student_id=0;
	char student_gender;
	int student_age;
	int social;
	int maths;
	int science;
	int student_marks;
	float student_avg;
	{
		student_id++;
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Student_info t1 = new Student_info();
		t1.student_name = "shashank";
		t1.student_gender = 'M';
		t1.student_age = 24;
		t1.social = 10;
		t1.maths = 20;
		t1.science = 30;
		t1.display();
		
		Student_info t2 = new Student_info();
		t2.student_name = "bharth";
		t2.student_gender = 'f';
		t2.student_age = 23;
		t2.social = 20;
		t2.maths = 20;
		t2.science = 20;
		t2.display();
	}
	void display() {
		int total= maths+social+science;
		float avg= total/3;
		System.out.println("**********************************");
		System.out.println("student_name = " + student_name);
		System.out.println("student_id = " + student_id);
		System.out.println("student_gender = " + student_gender);
		System.out.println("student_age = " + student_age);	
		System.out.println("Total_marks = " + total);
		System.out.println("student_age = " + avg);
		}

}
