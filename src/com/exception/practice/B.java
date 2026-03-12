package com.exception.practice;

public class B extends A {

	B(){
		System.out.println("B class condtructor");
	}
	public static void main(String[] args) {
		A a = new A();
		System.out.println("-----------");
		B a1 = new B();
		System.out.println("-----------");
		A a3 = new B();

	}

}
