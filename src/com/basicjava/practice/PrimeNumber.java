package com.basicjava.practice;

public class PrimeNumber {

	public static void main(String[] args) {
		int num = 17;
		boolean isPrime = true;
		
		for(int i = 2; i <= num / 2; i++) {
			//System.out.println("num: "+num+" i: "+i);
			if(num % i == 0) {
				isPrime = false;
				break;
			}
		}
		if(isPrime && num > 1) {
			System.out.println("Is prime");
		}else {
			System.out.println("Is not prime");
		}
		
	}
}
