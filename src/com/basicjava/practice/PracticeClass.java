package com.basicjava.practice;

import java.util.Scanner;

public class PracticeClass {

	public static void main(String[] args) {
		int[] arr = {12,1,45,67,1,5,89};
		int largest = 0;
		int secondLarge = 0;
		
		for(int i = 1; i < arr.length; i++) {
			if(arr[i] > largest) {
				secondLarge = largest;
				largest = arr[i];
			}else if(arr[i] > secondLarge && arr[i] != largest){
				secondLarge = arr[i];
			}
		}
		System.out.println(secondLarge);
	}
}
	