package com.optional;

import java.util.Optional;

public class UseOptional {

	public static void main(String[] args) {
		// Optional.of creates an Optional containing a non-null value.
		Optional<String> name = Optional.of("Rumia");
		System.out.println(name);

		// get retrieves the value inside the Optional; it throws an exception if empty.
		System.out.println(name.get());

		// isPresent returns true when an Optional contains a value.
		System.out.println(name.isPresent());

		// Optional.empty creates an Optional that contains no value.
		Optional<String> emptyBox = Optional.empty();
		System.out.println(emptyBox.isPresent());

		// isEmpty returns true when the Optional contains no value.
		System.out.println(emptyBox.isEmpty());

		// Optional.ofNullable creates an Optional that may contain a value or be empty.
		String city = null;
		Optional<String> cityOptional = Optional.ofNullable(city);
		System.out.println(cityOptional);

		// orElse provides a fallback value when the Optional is empty.
		System.out.println("City: " + cityOptional.orElse("City Unknown"));
	}

}
