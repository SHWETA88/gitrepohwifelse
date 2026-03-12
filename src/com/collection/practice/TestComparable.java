package com.collection.practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class TestComparable implements Comparable<TestComparable>{
	int rollNo;
    String name;

    TestComparable(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

	@Override
	public int compareTo(TestComparable o) {
		// TODO Auto-generated method stub
		return this.rollNo - o.rollNo;
	}
	
	public static void main(String[] args) {

        List<TestComparable> list = Arrays.asList(
                new TestComparable(3, "Amit"),
                new TestComparable(1, "Rahul"),
                new TestComparable(2, "Karan")
        );
        
        Collections.sort(list); // internally uses compareTo()

        for (TestComparable s : list) {
            System.out.println(s.rollNo + " - " + s.name);
        }
	}

}
