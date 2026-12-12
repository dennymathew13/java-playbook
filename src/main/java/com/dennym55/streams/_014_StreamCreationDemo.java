package com.dennym55.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class _014_StreamCreationDemo {

    public static void main(String[] args) {

        // 1. Stream from a collection
        List<Integer> numbers = List.of(10, 20, 30);

        numbers.stream()
                .forEach(System.out::println);

        // 2. Stream from individual values
        Stream.of("Java", "Spring", "Hibernate")
                .forEach(System.out::println);

        // 3. Stream from an array
        String[] names = {"John", "David", "Alex"};

        Arrays.stream(names)
                .forEach(System.out::println);

        // 4. Empty stream
        System.out.println(Stream.empty().count());
    }
}