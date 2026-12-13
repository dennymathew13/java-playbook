package com.dennym55.streams;

import java.util.List;

public class _028_FindFirstAndFindAnyDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // Find first even number
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 0)
                .findFirst());

        // Find any even number
        System.out.println(numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .findAny());

        // No matching element
        System.out.println(numbers.stream()
                .filter(n -> n > 100)
                .findFirst());

        // Provide a default value
        System.out.println(numbers.stream()
                .filter(n -> n > 100)
                .findFirst()
                .orElse(-1));
    }
}