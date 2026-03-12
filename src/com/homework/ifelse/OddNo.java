package com.homework.ifelse;

public class OddNo {
	
	public void oddNumber(int num) {
		
		if(num % 2 != 0) {
			System.out.println(" its a odd number: "+num);
		}else {
			System.out.println("its not a odd number.");
		}
	}
	
	public static void main(String[] args) {
		OddNo o = new OddNo();
		o.oddNumber(25);
	}

}
