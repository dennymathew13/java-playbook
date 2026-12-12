package com.dennym55.streams;

import java.util.List;

public class _016_FilterDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // Filter even numbers
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList());

        // Filter numbers greater than 3
        System.out.println(numbers.stream()
                .filter(n -> n > 3)
                .toList());

        // Multiple conditions
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 0)
                .filter(n -> n > 3)
                .toList());

        // Filter strings
        List<String> names = List.of("Java", "Spring", "JavaScript");

        System.out.println(names.stream()
                .filter(s -> s.startsWith("Java"))
                .toList());
    }
}