package com.dennym55.streams;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class _049_EmployeeAndCourseInterviewProblems {

    record Employee(String name, String department,
                    int age, int salary) {}

    record Course(String name, String category, int students) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("John", "IT", 30, 50000),
                new Employee("David", "IT", 35, 80000),
                new Employee("Alex", "HR", 28, 40000),
                new Employee("Sam", "HR", 32, 60000)
        );

        // 1. Find highest-paid employee
        System.out.println(employees.stream()
                .max(Comparator.comparingInt(Employee::salary))
                .orElseThrow()
                .name());

        // 2. Find second-highest distinct salary
        System.out.println(employees.stream()
                .map(Employee::salary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow());

        // 3. Sort by salary, age and name - all descending
        System.out.println(employees.stream()
                .sorted(Comparator.comparingInt(Employee::salary)
                        .thenComparingInt(Employee::age)
                        .thenComparing(Employee::name)
                        .reversed())
                .map(Employee::name)
                .toList());

        // 4. Group employee names by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.mapping(
                                Employee::name,
                                Collectors.toList()
                        )
                )));

        // 5. Average salary by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingInt(Employee::salary)
                )));

        // 6. Highest salary by department
        System.out.println(employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.reducing(
                                0,
                                Employee::salary,
                                Integer::max
                        )
                )));

        // 7. Employees earning above average salary
        double average = employees.stream()
                .mapToInt(Employee::salary)
                .average()
                .orElse(0);

        System.out.println(employees.stream()
                .filter(e -> e.salary() > average)
                .map(Employee::name)
                .toList());

        List<Course> courses = List.of(
                new Course("Java", "Programming", 100),
                new Course("Spring", "Programming", 150),
                new Course("Docker", "DevOps", 80),
                new Course("Kubernetes", "DevOps", 120)
        );

        // 8. Total students by course category
        System.out.println(courses.stream()
                .collect(Collectors.groupingBy(
                        Course::category,
                        Collectors.summingInt(Course::students)
                )));

        // 9. Top two courses by student count
        System.out.println(courses.stream()
                .sorted(Comparator.comparingInt(Course::students)
                        .reversed())
                .limit(2)
                .map(Course::name)
                .toList());
    }
}