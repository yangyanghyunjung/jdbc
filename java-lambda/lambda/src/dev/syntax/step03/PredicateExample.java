package dev.syntax.step03;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class PredicateExample {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Ariana");
		
		Predicate<String> startWithA = name -> name.startsWith("A");
		
		List<String> filteredNames = names.stream()
										.filter(startWithA)
										.collect(Collectors.toList());
		
		System.out.println(filteredNames);
	}

}
