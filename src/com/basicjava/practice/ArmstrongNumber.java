package com.basicjava.practice;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int num = 153;
		int total = 0;
		int temp = num;
		
		while(num != 0) {
			int digit = num % 10;
			total += digit * digit * digit;
			num  = num / 10;
		}
		System.out.println(temp+ "is number and total is "+total);
		if(temp == total) {
			System.out.println("Its armstrong number");
		}else {
			System.out.println("Its not a armstrong number");
		}
	}

}
