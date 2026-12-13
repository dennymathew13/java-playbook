package com.dennym55.streams;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class _033_StreamGenerationDemo {

    public static void main(String[] args) {

        // Generate numbers from 1 to 4
        System.out.println(IntStream.range(1, 5)
                .boxed()
                .toList());

        // Generate numbers from 1 to 5
        System.out.println(IntStream.rangeClosed(1, 5)
                .boxed()
                .toList());

        // Generate first five even numbers
        System.out.println(Stream.iterate(2, n -> n + 2)
                .limit(5)
                .toList());

        // Generate powers of two
        System.out.println(Stream.iterate(1, n -> n * 2)
                .limit(5)
                .toList());

        // Generate repeated values
        System.out.println(Stream.generate(() -> "Java")
                .limit(3)
                .toList());

        // Java 9 - iterate with stopping condition
        System.out.println(Stream.iterate(1, n -> n <= 5, n -> n + 1)
                .toList());
    }
}