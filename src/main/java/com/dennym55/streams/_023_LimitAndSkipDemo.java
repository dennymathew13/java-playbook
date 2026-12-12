package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;

public class _023_LimitAndSkipDemo {

    public static void main(String[] args) {

        List<Integer> numbers =
                List.of(10, 20, 30, 40, 50, 60);

        // First three elements
        System.out.println(numbers.stream()
                .limit(3)
                .toList());

        // Skip first three elements
        System.out.println(numbers.stream()
                .skip(3)
                .toList());

        // Pagination - second page of size 2
        System.out.println(numbers.stream()
                .skip(2)
                .limit(2)
                .toList());

        // Find top three highest numbers
        System.out.println(numbers.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList());

        // Find second-highest distinct number
        System.out.println(numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow());
    }
}
