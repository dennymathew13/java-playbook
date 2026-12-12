package com.dennym55.streams;

import java.util.Arrays;
import java.util.List;

public class _018_FlatMapDemo {

    public static void main(String[] args) {

        List<List<Integer>> numbers = List.of(
                List.of(1, 2),
                List.of(3, 4),
                List.of(5, 6)
        );

        // Using map()
        System.out.println(numbers.stream()
                .map(list -> list)
                .toList());

        // Using flatMap()
        System.out.println(numbers.stream()
                .flatMap(integers -> integers.stream())
                .toList());

        // Split sentences into individual words
        List<String> sentences = List.of(
                "Hello Java",
                "Learn Spring"
        );

        System.out.println(sentences.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .toList());
    }
}