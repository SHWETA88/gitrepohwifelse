package com.basicjava.practice;

public class StatementWordReverse {
	
	public static void main(String[] args) {
		
		reverseUsingStringBuffer("Hello Shweta, Good morning");
		
		String statement = "Welcome to java testing";
		
		//String[] words = statement.split(" ");
		
		String reverseStatement = " ";
		
		for(int i = statement.length() - 1; i >= 0; i--) {
			reverseStatement += statement.charAt(i);
		}
		System.out.println(reverseStatement);
	}
	
	public static void reverseUsingStringBuffer(String statement) {
		String reverse = new StringBuilder(statement).reverse().toString();		
		System.out.println(reverse);
	}

}
