package com.dennym55.streams;

import java.util.List;

public class _027_MatchingOperationsDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(2, 4, 6, 7, 8);

        // Is at least one number even?
        System.out.println(numbers.stream()
                .anyMatch(n -> n % 2 == 0));

        // Are all numbers even?
        System.out.println(numbers.stream()
                .allMatch(n -> n % 2 == 0));

        // Are there no negative numbers?
        System.out.println(numbers.stream()
                .noneMatch(n -> n < 0));
    }
}