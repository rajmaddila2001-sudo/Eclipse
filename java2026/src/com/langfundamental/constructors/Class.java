package com.langfundamental.constructors;

class A {
    A(int x) {
        System.out.println("A");
    }
}

class B extends A {
    B() {
        super(10);
        System.out.println("B");
    }

    public static void main(String[] args) {
        B obj = new B();
    }
}