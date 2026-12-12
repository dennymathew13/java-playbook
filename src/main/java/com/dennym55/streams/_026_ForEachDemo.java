package com.dennym55.streams;

import java.util.List;

public class _026_ForEachDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // Sequential stream
        numbers.stream()
                .forEach(n -> System.out.print(n + "*"));

        System.out.println();

        // Parallel stream
        numbers.parallelStream()
                .forEach(n -> System.out.print(n + " "));

        System.out.println();

        // Parallel stream preserving order
        numbers.parallelStream()
                .forEachOrdered(n -> System.out.print(n + " "));
    }
}
