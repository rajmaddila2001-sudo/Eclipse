package com.langfundamental.constructors;
class Grandparent {
	void show() {
	System.out.println("Grand Parent Class");
	}
}
class Parent extends Grandparent{
	void show() {
	System.out.println("parent class");
	}
}
class Child extends Parent{
	void show() {


		((Grandparent)this).show();
		System.out.println("Child class");
	}
}
public class Inheritance {
	String name;
	public static void main(String[] args) {
		Child c = new Child();
        c.show();
		
	}

}
