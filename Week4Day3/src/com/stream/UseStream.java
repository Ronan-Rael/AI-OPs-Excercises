package com.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseStream {

	public static void main(String[] args) {
		ArrayList<String> memberName = new ArrayList<>();
		memberName.add("Martha");
		memberName.add("Marco");
		memberName.add("Maribel");
		memberName.add("Renko");
		memberName.add("Ran");
		memberName.add("Maribel");
		memberName.add("Maribel");
		memberName.add("Marco");
		
		memberName.stream()
		.filter(s -> s.startsWith("M"))
		.map(String::toUpperCase)
		//.forEach(s -> System.out.println(s));
		.sorted()
		.forEach(System.out::println);
		
		List<String> result = memberName.stream()
				.sorted()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		
		System.out.println(result);
		
		boolean matchToResult = memberName.stream().anyMatch(s -> s.startsWith("Jul"));
		System.out.println(matchToResult);
		
		boolean matchToResult2 = memberName.stream().allMatch(s -> s.startsWith("Jul"));
		System.out.println(matchToResult2);
		
		long total = memberName.stream().filter(s -> s.startsWith("R")).count();
		System.out.println(total);
		
		memberName.stream().distinct().forEach(System.out::println);
		
		memberName.stream().limit(2).forEach(System.out::println);
		
		System.out.println("Use Skip and Limit");
		
		memberName.stream().skip(3).limit(2).forEach(System.out::println);
		
		
	}

}
