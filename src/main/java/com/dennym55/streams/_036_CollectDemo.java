package com.dennym55.streams;

import java.util.List;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class _036_CollectDemo {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(5, 2, 3, 2, 1, 5);

        // Collect into a List
        System.out.println(numbers.stream()
                .collect(Collectors.toList()));

        // Java 16 - unmodifiable List
        System.out.println(numbers.stream()
                .toList());

        // Collect into a Set - removes duplicates
        System.out.println(numbers.stream()
                .collect(Collectors.toSet()));

        // Collect into a specific collection
        ArrayList<Integer> arrayList = numbers.stream()
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println(arrayList);

        // Collect into a sorted Set
        TreeSet<Integer> treeSet = numbers.stream()
                .collect(Collectors.toCollection(TreeSet::new));

        System.out.println(treeSet);
    }
}