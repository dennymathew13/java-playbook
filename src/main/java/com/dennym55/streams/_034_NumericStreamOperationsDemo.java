package com.dennym55.streams;

import java.util.List;
import java.util.IntSummaryStatistics;

public class _034_NumericStreamOperationsDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        // Calculate sum
        System.out.println(numbers.stream()
                .mapToInt(Integer::intValue)
                .sum());

        // Calculate average
        System.out.println(numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0));

        // Calculate all statistics in one operation
        IntSummaryStatistics stats = numbers.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        System.out.println(stats.getCount());
        System.out.println(stats.getSum());
        System.out.println(stats.getMin());
        System.out.println(stats.getMax());
        System.out.println(stats.getAverage());

        // Convert primitive Stream back to object Stream
        System.out.println(numbers.stream()
                .mapToInt(Integer::intValue)
                .boxed()
                .toList());
    }
}