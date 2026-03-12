package com.basicjava.practice;

import java.util.Iterator;

public class ArrayAscOrder {

	public static void main(String[] args) {
		int[] arr = {1,4,8,7,3,2,0};
		
		int first = 0;
		int second = 0;
		
		for (int num : arr) {
			if(num >= first) {	
				second = first;
				first = num;
			}else if(num > second && num != first) {
				second = num;
				
			}
		}
		System.out.println("second highest number: "+second);
	}

}
