package com.string.functionpractice;

public class StringToByteArray {

	public static void main(String[] args) {
		String s = "Hello";
		byte[] b = s.getBytes();
		
		for (byte c : b) {
			System.out.println(c);
		}

	}

}
