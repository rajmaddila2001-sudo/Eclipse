package com.langfundamental.constructors;

public class Book {
	String bookname;
	String authorname;
	double price;
	int released;

	Book(String bookname, String authorname, double price, int released) {
		this.bookname = bookname;
		this.authorname = authorname;
		this.price = price;
		this.released = released;
		System.out.println("Four arg constructor");
	}

	Book(String bookname, String authorname, double price) {
		this("steve jobs", "Walter", 200.0, 2025);
		System.out.println("Three arg constructor");
	}

	Book(String bookname, String authorname) {
		this("steve jobs", "Walter", 200.0);
		System.out.println("Two arg constructor");
	}

	Book(String bookname) {
		this("steve jobs", "Walter");
		System.out.println("one arg constructor");
	}

	Book() {
		this("steve jobs");
		System.out.println("no arg constructors");
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Book b1 = new Book();
		b1.show();

	}

	void show() {
		System.out.println("Book name = " + bookname);
		System.out.println("Authorname = " + authorname);
		System.out.println("price = " + price);
		System.out.println("released date = " + released);

	}
}
