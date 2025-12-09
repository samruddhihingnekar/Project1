package com.velocity;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(12);
		al.add(13);
		al.add(14);
		
		for(Integer num :al){
			System.out.println(num);
		}
	}

}
