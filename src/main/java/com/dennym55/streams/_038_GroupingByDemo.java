package com.dennym55.streams;

import java.util.List;
import java.util.stream.Collectors;

public class _038_GroupingByDemo {

    record Employee(String name, String department, int salary) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("John", "IT", 50000),
                new Employee("Alex", "HR", 40000),
                new Employee("David", "IT", 60000),
                new Employee("Sam", "HR", 45000)
        );

        // Group employees by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::department)));

        // Count employees in each department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.counting()
                )));

        // Calculate total salary by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.summingInt(Employee::salary)
                )));

        // Group strings by length
        System.out.println(List.of("Java", "SQL", "HTML", "Spring")
                .stream()
                .collect(Collectors.groupingBy(String::length)));
    }
}