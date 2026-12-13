package com.dennym55.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _039_PartitioningByDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // Partition into even and odd numbers
        Map<Boolean, List<Integer>> result = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(result);

        // Retrieve individual partitions
        System.out.println(result.get(true));
        System.out.println(result.get(false));

        // Count elements in each partition
        System.out.println(numbers.stream()
                .collect(Collectors.partitioningBy(
                        n -> n % 2 == 0,
                        Collectors.counting()
                )));

        // When all elements satisfy the condition
        System.out.println(numbers.stream()
                .collect(Collectors.partitioningBy(n -> n > 0)));
    }
}