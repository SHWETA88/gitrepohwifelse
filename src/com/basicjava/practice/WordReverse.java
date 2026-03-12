package com.basicjava.practice;

import java.util.Iterator;

public class WordReverse {

	public static void main(String[] args) {
		String word = "Shweta";
		
		String reverse = " ";
		
		for(int i = word.length()-1; i >= 0	; i--) {
			reverse += word.charAt(i);
		}

		System.out.println("Original: "+word+", Reverse: "+reverse);
	}

}
