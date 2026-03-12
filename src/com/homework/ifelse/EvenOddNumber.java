package com.homework.ifelse;

public class EvenOddNumber {
	
	public void evenOddNo(int num) {
		
		if(num % 2 == 0) {
			System.out.println("Its a even number: "+num);
		}else {
			System.out.println("Its a odd number: "+num);
		}
	}
	
	public static void main(String[] args) {
		EvenOddNumber eo = new EvenOddNumber();
		eo.evenOddNo(24);
	}

}
