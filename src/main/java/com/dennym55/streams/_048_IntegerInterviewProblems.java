package com.dennym55.streams;

import java.util.List;
import java.util.Set;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class _048_IntegerInterviewProblems {

    public static void main(String[] args) {

        List<Integer> numbers =
                List.of(10, 30, 20, 50, 30, 40, 50, 10);

        // 1. Find top three distinct numbers
        System.out.println(numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList());

        // 2. Find second-highest distinct number
        System.out.println(numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow());

        // 3. Calculate frequency of each number
        Map<Integer, Long> frequency = numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(frequency);

        // 4. Find duplicate numbers
        System.out.println(frequency.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .sorted()
                .toList());

        // 5. Find numbers occurring exactly once
        System.out.println(frequency.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .sorted()
                .toList());

        // 6. Find common elements between two collections
        Set<Integer> other = Set.of(10, 20, 60, 70);

        System.out.println(numbers.stream()
                .filter(other::contains)
                .distinct()
                .toList());

        // 7. Find elements not present in another collection
        System.out.println(numbers.stream()
                .filter(n -> !other.contains(n))
                .distinct()
                .toList());

        // 8. Calculate sum of distinct numbers
        System.out.println(numbers.stream()
                .distinct()
                .mapToInt(Integer::intValue)
                .sum());
    }
}