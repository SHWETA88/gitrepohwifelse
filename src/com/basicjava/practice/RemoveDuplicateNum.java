package com.basicjava.practice;

import java.util.HashSet;

public class RemoveDuplicateNum {
	
	public static void main(String[] args) {
		int arr[] = {1,2,4,2,1,5,7,8,3,4,3,7,6};
		
		HashSet<Integer> hs = new HashSet<>();
		
		for (int i : arr) {
			hs.add(i);
		}
		
		System.out.println(hs);
		
	}

}
