package com.dennym55.streams;

import java.util.List;

public class _030_ReduceDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // Sum using lambda
        System.out.println(numbers.stream()
                .reduce(0, (a, b) -> a + b));

        // Sum using method reference
        System.out.println(numbers.stream()
                .reduce(0, Integer::sum));

        // Product
        System.out.println(numbers.stream()
                .reduce(1, (a, b) -> a * b));

        // Without identity - returns Optional
        System.out.println(numbers.stream()
                .reduce(Integer::sum));

        // Identity, accumulator and combiner
        System.out.println(numbers.parallelStream()
                .reduce(0, Integer::sum, Integer::sum));
    }
}