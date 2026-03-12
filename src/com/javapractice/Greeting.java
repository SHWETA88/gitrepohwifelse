package com.javapractice;

public interface Greeting {
	int sayHello(int a, int b);
	
	default void test() {
		System.out.println(" in default method");
	}
	
	static void test1() {
		System.out.println("In static method");
	}
	
}
