package com.dennym55.streams;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.DoubleStream;

public class _032_PrimitiveStreamsDemo {

    public static void main(String[] args) {

        // IntStream
        System.out.println(IntStream.of(10, 20, 30)
                .sum());

        // LongStream
        System.out.println(LongStream.of(100L, 200L, 300L)
                .sum());

        // DoubleStream
        System.out.println(DoubleStream.of(1.5, 2.5, 3.5)
                .sum());

        List<Integer> numbers = List.of(10, 20, 30);

        // Convert Stream<Integer> to IntStream
        System.out.println(numbers.stream()
                .mapToInt(Integer::intValue)
                .sum());

        // Convert IntStream to Stream<Integer>
        System.out.println(IntStream.of(10, 20, 30)
                .boxed()
                .toList());

        // Convert strings into their primitive lengths
        System.out.println(List.of("Java", "Spring")
                .stream()
                .mapToInt(String::length)
                .sum());
    }
}