package com.dennym55.streams;

import java.util.List;
import java.util.function.Predicate;

public class _012_BehaviorParameterizationDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        filterAndPrint(numbers, n -> n % 2 == 0);

        filterAndPrint(numbers, n -> n % 2 != 0);

        filterAndPrint(numbers, n -> n > 4);
    }

    static void filterAndPrint(
            List<Integer> numbers,
            Predicate<Integer> condition) {

        numbers.stream()
                .filter(condition)
                .forEach(System.out::println);
    }
}