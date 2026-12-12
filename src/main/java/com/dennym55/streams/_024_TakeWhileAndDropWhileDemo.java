package com.dennym55.streams;

import java.util.List;

public class _024_TakeWhileAndDropWhileDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(2, 4, 6, 7, 8, 10);

        // Take elements until the first odd number
        System.out.println(numbers.stream()
                .takeWhile(n -> n % 2 == 0)
                .toList());

        // Drop elements until the first odd number
        System.out.println(numbers.stream()
                .dropWhile(n -> n % 2 == 0)
                .toList());

        // Filter all even numbers
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList());
    }
}