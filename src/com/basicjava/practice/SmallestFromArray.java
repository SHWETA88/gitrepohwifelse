package com.basicjava.practice;

public class SmallestFromArray {
	
	public static void main(String[] args) {
		
		int[] arr = {8,9,1,4,10,7,0};
		
		int max = 0;
		int min = 0;
		
		for (int num : arr) {
			if(num > max) 
				max = num;
			if(num < min) 
				min = num;
		}
		
		System.out.println("max number: "+max);
		System.out.println("min number: "+min);
	}
}
