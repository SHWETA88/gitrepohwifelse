package com.basicjava.practice;

public class SumDigitNum {
	
	public static void main(String[] args) {
		
		int num  = 16734;
		int sum  = 0;
		
		while(num > 0) {
			int digit = num % 10;
			sum = sum + digit;
			num = num / 10;
		}
		
		System.out.println(sum);
	}

}
