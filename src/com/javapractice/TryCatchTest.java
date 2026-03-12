package com.javapractice;

public class TryCatchTest {
	
	public static void main(String[] args) {
		
		System.out.println(test());
	}
	
	public static String test() {
		System.out.println("inside");
		try {
			int sum = 10/0;
			System.out.println("inside try block");
		}
		finally {
			
		}
		return null;
		
	}
}
