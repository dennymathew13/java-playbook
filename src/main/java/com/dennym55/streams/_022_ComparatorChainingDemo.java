package com.dennym55.streams;

import java.util.Comparator;
import java.util.List;

public class _022_ComparatorChainingDemo {

    record Employee(String name, int age, int salary) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("John", 30, 50000),
                new Employee("David", 35, 60000),
                new Employee("Alex", 28, 60000),
                new Employee("Bob", 35, 60000),
                new Employee("Sam", 40, 40000)
        );

        employees.stream()
                .sorted(
                        Comparator.comparingInt(Employee::salary)
                                .reversed()
                                .thenComparing(
                                        Comparator.comparingInt(Employee::age)
                                                .reversed()
                                )
                                .thenComparing(Employee::name)
                )
                .forEach(System.out::println);
    }
}