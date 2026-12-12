package com.dennym55.streams;

import java.util.List;

public class _017_MapDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // Square each number
        System.out.println(numbers.stream()
                .map(n -> n * n)
                .toList());

        List<String> names = List.of("Java", "Spring", "Hibernate");

        // Convert to uppercase
        System.out.println(names.stream()
                .map(String::toUpperCase)
                .toList());

        // Convert String to Integer
        System.out.println(names.stream()
                .map(String::length)
                .toList());

        // Combine filter and map
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .toList());
    }
}