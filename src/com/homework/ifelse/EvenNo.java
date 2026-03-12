package com.homework.ifelse;

public class EvenNo {

	public void evenNumber(int num) {
		
		if(num % 2 == 0) {
			System.out.println("It's an even number: "+num);
		}else {
			System.out.println("It's not a even number");
		}
	}
	public static void main(String[] args) {
		EvenNo e = new EvenNo();
		e.evenNumber(26);
	}
}
