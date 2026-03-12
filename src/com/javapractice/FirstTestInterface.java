package com.javapractice;

public interface FirstTestInterface {

	default void test() {
		System.out.println("in default method");
	}
	
	static void teststatic() {
		System.out.println("in static interface method");
	}
}
