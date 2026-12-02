package com.lambda;

import java.util.ArrayList;

public class UseAddableWithLambda {

	public static void main(String[] args) {
		Addable ad1 = (a,b) -> a+b;
		System.out.println(ad1.add(0, 2));
		
		Addable ad2 = (int a,int b) -> {return (a + b);};
		System.out.println(ad2.add(4, 50));
		
		ArrayList<String> arrs = new ArrayList<>();
		arrs.add("2");
		arrs.add("6");
		arrs.add("1");
		
		arrs.forEach(x -> {System.out.println(x);});
		
		

	}

}
