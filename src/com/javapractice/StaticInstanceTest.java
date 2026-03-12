package com.javapractice;

public class StaticInstanceTest {
	
	StaticInstanceTest(){
		this(10);
		System.out.println("in default constructor");
		
	}
	
	StaticInstanceTest(int i){
		System.out.println(i);
	}
	
	public static void main(String[] args) {
		
		StaticInstanceTest s = new StaticInstanceTest();
	}

}
