package com.dennym55.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class _043_CollectionAndMapOperationsDemo {

    public static void main(String[] args) {

        List<Integer> numbers =
                new ArrayList<>(List.of(1, 2, 3, 4, 5));

        // Replace each element with its square
        numbers.replaceAll(n -> n * n);

        System.out.println(numbers);

        // Remove even numbers
        numbers.removeIf(n -> n % 2 == 0);

        System.out.println(numbers);

        Map<String, Integer> scores = new TreeMap<>();
        scores.put("Java", 10);
        scores.put("Spring", 20);

        // Update an existing value
        scores.compute("Java", (key, value) -> value + 5);

        System.out.println(scores);

        // Insert only when the value is absent
        scores.computeIfAbsent("SQL", key -> 30);

        System.out.println(scores);

        // Update only when the value exists
        scores.computeIfPresent("Spring", (key, value) -> value + 10);

        System.out.println(scores);

        // Merge an existing value
        scores.merge("Java", 5, Integer::sum);

        // Insert when the key is absent
        scores.merge("Docker", 10, Integer::sum);

        System.out.println(scores);

        // Word frequency using merge()
        Map<String, Integer> frequency = new TreeMap<>();

        List.of("Java", "SQL", "Java", "Spring", "Java")
                .forEach(word -> frequency.merge(word, 1, Integer::sum));

        System.out.println(frequency);
    }
}