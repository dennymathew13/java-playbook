package com.dennym55.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _041_AdvancedGroupingDemo {

    record Employee(
            String name,
            String department,
            int salary,
            List<String> skills
    ) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("John", "IT", 50000,
                        List.of("Java", "SQL")),
                new Employee("David", "IT", 70000,
                        List.of("Java", "Spring")),
                new Employee("Alex", "HR", 40000,
                        List.of("Excel")),
                new Employee("Sam", "HR", 60000,
                        List.of("Excel", "Management"))
        );

        // Group employee names by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.mapping(
                                Employee::name,
                                Collectors.toList()
                        )
                )));

        // Count employees earning above 50000 per department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.filtering(
                                e -> e.salary() > 50000,
                                Collectors.counting()
                        )
                )));

        // Collect unique skills by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.flatMapping(
                                e -> e.skills().stream(),
                                Collectors.toSet()
                        )
                )));

        // Multi-level grouping: department and salary category
        Map<String, Map<Object, Long>> x=(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.groupingBy(
                                e -> e.salary() > 50000
                                        ? "High" : "Low",
                                Collectors.counting()
                        )
                )));
    }
}