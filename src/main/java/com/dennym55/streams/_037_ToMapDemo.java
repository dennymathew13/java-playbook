package com.dennym55.streams;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class _037_ToMapDemo {

    record Employee(int id, String name, int salary) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "John", 50000),
                new Employee(2, "Alex", 60000),
                new Employee(3, "David", 70000)
        );

        // Employee ID as key, name as value
        Map<Integer, String> names = employees.stream()
                .collect(Collectors.toMap(
                        Employee::id,
                        Employee::name
                ));

        System.out.println(names);

        // Employee ID as key, entire Employee as value
        Map<Integer, Employee> employeeMap = employees.stream()
                .collect(Collectors.toMap(
                        Employee::id,
                        Function.identity()
                ));

        System.out.println(employeeMap.get(2));

        List<String> words = List.of("Java", "Spring", "SQL", "Java");

        // Handle duplicate keys
        System.out.println(words.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        String::length,
                        (existing, incoming) -> existing
                )));

        // Count word frequency using merge function
        System.out.println(String.valueOf(words.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        word -> 1,
                        Integer::sum,
                        TreeMap::new
                ))));
    }
}