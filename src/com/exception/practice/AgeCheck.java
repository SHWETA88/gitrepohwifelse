package com.exception.practice;

public class AgeCheck {
	static int age = 10;
	
	public static void main(String[] args) throws AgeLimit {
			//jar ithe try chatch madhe hi exception handle kili tr method signature madhe throws karaychi garj nahi 
			if(age < 18) {
				throw new AgeLimit("Age is less than 18, not valid for voating");
			}
		

	}

}
