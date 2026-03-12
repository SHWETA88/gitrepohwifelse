package com.basicjava.practice;

public class FibonacciSerises {
	
	public static void main(String[] args) {
		int start = 0;
		int end = 10;
		int fib = 1;
		
		for(int i=0;i<=end; i++) {
			System.out.print(start+" ");
			int sum = start + fib;
			fib = start;
			start = sum;
		}
	}
}
