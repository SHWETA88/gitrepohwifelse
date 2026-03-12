package com.basicjava.practice;

public class FindError {
	public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        int result = 10 / 0;
        for (int i = 0; i <= numbers.length; i++) {
            sum += numbers[i];
        }
        
        System.out.println("Sum: " + sum);
    }
}

