package com.langfundamental.constructors;

public class Studentmarks {
	String studentname;
	int maths;
	int eng;
	int sci;

	Studentmarks(String studentname, int maths, int eng, int sci) {
		this.maths = maths;
		this.eng = eng;
		this.sci = sci;
		this.studentname = studentname;

	}

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");

		Studentmarks s = new Studentmarks("Shanshank", 90, 50, 60);
		s.hello();
		Studentmarks s1 = new Studentmarks("Raj", 90, 50, 60);
		s1.hello();
		System.out.println("MAIN METHOD ENDED");

	}

	void hello() {
		int t = eng + sci + maths;
		double avg = t / 3.0;
		System.out.println("maths marks =" + maths);
		System.out.println("eng marks =" + eng);
		System.out.println("sci marks =" + sci);
		System.out.println("total marks =" + t);
		System.out.println("avg =" + avg);

		System.out.println("******************");

	}
}
