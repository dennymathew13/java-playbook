package com.dennym55.streams;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class _047_StringInterviewProblems {

    public static void main(String[] args) {

        String input = "programming";

        // 1. Count character frequency
        Map<Character, Long> frequency = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        System.out.println(frequency);

        // 2. Find duplicate characters
        System.out.println(frequency.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList());

        // 3. Find first non-repeated character
        System.out.println(frequency.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow());

        // 4. Remove duplicate characters
        System.out.println(input.chars()
                .distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining()));

        // 5. Find most frequent character
        System.out.println(frequency.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow());

        // 6. Sort characters
        System.out.println(sortCharacters(input));

        // 7. Reverse alphabetical sorting
        System.out.println(input.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.joining()));

        // 8. Check whether two strings are anagrams
        System.out.println(
                sortCharacters("listen")
                        .equals(sortCharacters("silent"))
        );
    }

    private static String sortCharacters(String input) {

        return input.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }
}