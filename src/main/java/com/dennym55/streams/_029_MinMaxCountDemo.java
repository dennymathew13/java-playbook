package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;

public class _029_MinMaxCountDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 40, 20, 50, 30);

        // Minimum number
        System.out.println(numbers.stream()
                .min(Integer::compareTo));

        // Maximum number
        System.out.println(numbers.stream()
                .max(Integer::compareTo));

        // Total number of elements
        System.out.println(numbers.stream()
                .count());

        // Count numbers greater than 25
        System.out.println(numbers.stream()
                .filter(n -> n > 25)
                .count());

        List<String> names = List.of("Java", "Spring", "Hibernate");

        // Find longest string
        System.out.println(names.stream()
                .max(Comparator.comparingInt(String::length)));

        // Find shortest string
        System.out.println(names.stream()
                .min(Comparator.comparingInt(String::length)));
    }
}