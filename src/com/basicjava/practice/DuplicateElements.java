package com.basicjava.practice;

public class DuplicateElements {
	public static void main(String[] args) {
		int arr[] = {2,5,3,4,6,2,5,7,8,4,6};
		
		for(int i = 0; i<arr.length; i++) {
			int count =0;
			for(int j = 0; j< arr.length; j++) {
				if(arr[i] == arr[j]) {
					count++;
				}
			}
			if(count >=2 ) {
				boolean alreadyPrinted = false;
				
				for(int k = 0; k < i; k++) {
					if(arr[k] == arr[i]) {
						alreadyPrinted = true;
						break;
					}
				}
				if(!alreadyPrinted) {
					System.out.println(arr[i]);
				}
			}
		}
			
	}
}
