package com.homework.ifelse;

import java.util.Scanner;

public class NumberAccept {
	
	public void evenOdd() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int num = sc.nextInt();
		
		if(num % 2 == 0 ) {
			System.out.println("it is a even number");
		}else {
			System.out.println("its odd number");
		}
	}
	
	public void findNUmber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int num = sc.nextInt();
		
		if(num == 0 ) {
			System.out.println("its zero");
		}else if(num < 0) {
			System.out.println("its negative number");
		}else if(num > 0) {
			System.out.println("its positive number");
		}
	}
	
	public void sumTwoNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number: ");
		int num = sc.nextInt();
		System.out.println("Enter 2nd number: ");
		int num1 = sc.nextInt();
		
		if(num % 2 ==0 && num1 % 2 == 0) {
			int sum = num + num1;
			System.out.println(" Sum of 2 even number is :"+sum);
		}else if(num % 2 != 0 && num1 % 2 != 0) {
			int sum = num + num1;
			System.out.println("Sum of 2 odd number is: "+sum);	
		}else {
			System.out.println("Both the number are not even or odd, please enter both number even or odd!!!!");
		}
	}
	
	public static void main(String[] args) {
		NumberAccept na = new NumberAccept();
		na.sumTwoNumber();
	}

}
