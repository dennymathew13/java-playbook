package com.dennym55.streams;

import java.util.List;

public class _015_StreamPipelineDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> result = numbers.stream()       // Source
                .filter(n -> n % 2 == 0)             // Intermediate
                .map(n -> n * n)                     // Intermediate
                .toList();                           // Terminal

        System.out.println(result);
    }
}