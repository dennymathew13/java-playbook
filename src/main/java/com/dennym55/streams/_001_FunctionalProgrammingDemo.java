package com.dennym55.streams;

import java.util.List;

public class _001_FunctionalProgrammingDemo {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        for (Integer number : numbers) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }
        numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
    }
}
