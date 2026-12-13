package com.dennym55.streams;

import java.util.List;
import java.util.Spliterator;
import java.util.stream.IntStream;

public class _046_ParallelStreamDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // Create a Spliterator
        Spliterator<Integer> first = numbers.spliterator();

        // Split into two portions
        Spliterator<Integer> second = first.trySplit();

        second.forEachRemaining(System.out::println);

        System.out.println("Remaining portion:");

        first.forEachRemaining(System.out::println);

        // Sequential processing
        System.out.println(numbers.stream()
                .map(n -> n * n)
                .toList());

        // Parallel processing
        System.out.println(numbers.parallelStream()
                .map(n -> n * n)
                .toList());

        // Observe threads involved
        IntStream.rangeClosed(1, 5)
                .parallel()
                .forEach(n -> System.out.println(
                        n + " : " + Thread.currentThread().getName()
                ));
    }
}