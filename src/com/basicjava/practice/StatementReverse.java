package com.basicjava.practice;

public class StatementReverse {

	public static void main(String[] args) {
		
		String statement = "Hello welcome to java world";
		
		String[] words = statement.split(" ");
		
		String reverseStatement = "";
		
		for(int i= words.length - 1; i >= 0; i--) {
			reverseStatement += words[i]+" ";
		}
		
		System.out.println(reverseStatement);	
	}
}
