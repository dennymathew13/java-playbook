package com.dennym55.streams;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class _042_AdvancedCollectorsDemo {

    public static void main(String[] args) {

        List<String> names = List.of("Java", "Spring", "SQL");

        // Join strings with a delimiter
        System.out.println(names.stream()
                .collect(Collectors.joining(", ")));

        // Join with prefix and suffix
        System.out.println(names.stream()
                .collect(Collectors.joining(", ", "[", "]")));

        // Collect and then transform the result
        System.out.println(Optional.ofNullable(names.stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        List::size
                ))));

        List<Integer> numbers = List.of(10, 20, 30);

        // Combine results of two collectors - Java 12
        System.out.println(Optional.ofNullable(numbers.stream()
                .collect(Collectors.teeing(
                        Collectors.summingInt(Integer::intValue),
                        Collectors.counting(),
                        (sum, count) -> (double) sum / count
                ))));

        // Custom collector
        Collector<String, ArrayList<String>, List<String>> custom =
                Collector.of(
                        ArrayList::new,
                        (list, name) -> list.add(name.toUpperCase()),
                        (left, right) -> {
                            left.addAll(right);
                            return left;
                        },
                        List::copyOf
                );

        System.out.println(names.stream().collect(custom));
    }
}