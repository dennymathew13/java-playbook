package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;

public class _020_SortedDemo {

    static void main(String[] args) {

        List<Integer> numbers = List.of(5, 2, 8, 1, 3);

        // Ascending order
        System.out.println(numbers.stream()
                .sorted()
                .toList());

        // Descending order
        System.out.println(numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList());

        List<String> names =
                List.of("Spring", "java", "Java", "Hibernate");

        // Natural ordering
        System.out.println(names.stream()
                .sorted()
                .toList());

        // Reverse ordering
        System.out.println(names.stream()
                .sorted(Comparator.reverseOrder())
                .toList());
    }
}
