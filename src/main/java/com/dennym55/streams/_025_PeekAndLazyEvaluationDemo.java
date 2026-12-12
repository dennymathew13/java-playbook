package com.dennym55.streams;

import java.util.List;

public class _025_PeekAndLazyEvaluationDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        var stream = numbers.stream()
                .peek(n -> System.out.println("Original: " + n))
                .filter(n -> n % 2 == 0)
                .peek(n -> System.out.println("Filtered: " + n))
                .map(n -> n * n)
                .peek(n -> System.out.println("Squared: " + n))
                .limit(2);

        System.out.println("Before terminal operation");

        System.out.println(stream.toList());
    }
}