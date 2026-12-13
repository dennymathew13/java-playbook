package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class _040_DownstreamCollectorsDemo {

    record Employee(String name, String department, int salary) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("John", "IT", 50000),
                new Employee("David", "IT", 70000),
                new Employee("Alex", "HR", 40000),
                new Employee("Sam", "HR", 60000)
        );

        // Count employees in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.counting()
                )));

        // Total salary in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.summingInt(Employee::salary)
                )));

        // Average salary in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingInt(Employee::salary)
                )));

        // Lowest-paid employee in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.minBy(
                                Comparator.comparingInt(Employee::salary)
                        )
                )));

        // Highest-paid employee in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(
                                Comparator.comparingInt(Employee::salary)
                        )
                )));
    }
}