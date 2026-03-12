package com.basicjava.practice;

public class SecondLargestNum {

	public static void main(String[] args) {
		
		int[] arr = {10,40,89,90,100,67,80,99};
		int largest = 0;
		int secondLargest = 0;
		
		//System.out.println(largest+","+secondLargest);
		
		for (int num : arr) {
			 if(num > largest) {
				 secondLargest = largest;
				 largest = num;
			}else if(num > secondLargest && num !=largest) {
				secondLargest = num;
			}
		}
		System.out.println(secondLargest);
	}
}
