package com.java8.practice;

public class LambdaUseClass{
	
	public static void main(String[] args) {
		FunctionalInterface_1 multi = (a , b) -> a * b;
		System.out.println(multi.multiplication(10, 4));
	}

}
