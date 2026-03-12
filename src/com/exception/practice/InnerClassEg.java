package com.exception.practice;

public class InnerClassEg {
	
	class Inner{
		public void m1() {
			System.out.println("In inner class");
		}
	}
	
	//calling inner class method in outer class method
	public void OuterClassMethod() {
		System.out.println("outerclass method");
		Inner i = new Inner();
		i.m1();
	}
	
	public static void main(String[] args) {
		InnerClassEg i1 = new InnerClassEg();
		i1.OuterClassMethod();
	}
	
	
	//calling inner class method directly in main 
	//public static void main(String[] args) {
	//	InnerClassEg i1 = new InnerClassEg();
	//	InnerClassEg.Inner i2 = i1.new Inner();
	//	i2.m1();
	//}

}
