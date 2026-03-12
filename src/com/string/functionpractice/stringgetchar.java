package com.string.functionpractice;

public class stringgetchar {
	
	public static void main(String[] args) {
		String s = "Java";
		char[] arr = new char[10];
		s.getChars(0, 3, arr, 0);
		System.out.println(arr);
	}
}
