package com.basicjava.practice;

import java.util.Iterator;

public class MissingNumber {

	public static void main(String[] args) {
		int[] arr = {1,2,4,5,6,7,8};
		int n = 8;
		int sum = 0;
		int total = n * (n + 1) / 2;
		
		for (int i : arr) {
			sum += i;
		}
		
		int missingNo = total - sum;
		
		System.out.println(missingNo);
	}

}
