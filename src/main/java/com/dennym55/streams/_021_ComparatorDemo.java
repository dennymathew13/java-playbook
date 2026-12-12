package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;

public class _021_ComparatorDemo {

    static void main(String[] args) {

        List<String> names =
                List.of("Java", "Spring", "Hibernate", "SQL");

        // Sort by length - ascending
        System.out.println(names
                .stream()
                .sorted(Comparator.comparing(String::length))
                .toList());

        // Sort by length - descending
        System.out.println(names.stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .toList());

        // Primitive comparator - avoids boxing
        System.out.println(names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .toList());

        // Custom comparator using lambda
        System.out.println(names.stream()
                .sorted((a, b) -> Integer.compare(a.length(), b.length()))
                .toList());
    }
}