package com.dennym55.streams;

import java.util.List;

public class _019_DistinctDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 2, 3, 3, 4);

        // Remove duplicate numbers
        System.out.println(numbers.stream()
                .distinct()
                .toList());

        List<String> names = List.of("Java", "Spring", "Java", "java");

        // Remove duplicate strings
        System.out.println(names.stream()
                .distinct()
                .toList());

        // Remove duplicates ignoring case
        System.out.println(names.stream()
                .map(String::toLowerCase)
                .distinct()
                .toList());

        // Count unique elements
        System.out.println(numbers.stream()
                .distinct()
                .count());
    }
}