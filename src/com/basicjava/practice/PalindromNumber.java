package com.basicjava.practice;

public class PalindromNumber {
	
	public static void main(String[] args) {
			
		int originalNumber = 1232;
		int num = originalNumber;
		int reverseNum = 0;
		while(num != 0) {
			int digit = num % 10;
			reverseNum = reverseNum * 10 + digit;
			num = num / 10;
		}
		
		if(originalNumber == reverseNum) {
			System.out.println("its is palindrome number " + originalNumber);
		}else {
			System.out.println("its not palindrome number " +originalNumber);
		}
	}

}
