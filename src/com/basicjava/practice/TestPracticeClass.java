package com.basicjava.practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestPracticeClass implements Comparable<TestPracticeClass> {
	int rollNo;
    String name;

    TestPracticeClass(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

	@Override
	public int compareTo(TestPracticeClass o) {
		// TODO Auto-generated method stub
		return this.rollNo - o.rollNo;
	}
	
	
    
	public static void main(String[] args) {

        List<TestPracticeClass> list = Arrays.asList(
                new TestPracticeClass(3, "Amit"),
                new TestPracticeClass(1, "Rahul"),
                new TestPracticeClass(2, "Karan")
        );
        
        Collections.sort(list); // internally uses compareTo()

        for (TestPracticeClass s : list) {
            System.out.println(s.rollNo + " - " + s.name);
        }
	}
}
