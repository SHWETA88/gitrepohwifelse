package com.string.functionpractice;

public class TestThread2{
	
	public static void main(String[] args) {
		//TestThreadPractice t = ;
		Thread t1 = new Thread(new TestThreadPractice());
		t1.start();
	}
}
