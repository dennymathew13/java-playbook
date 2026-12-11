package com.dennym55.streams;

import java.util.function.UnaryOperator;
import java.util.function.BinaryOperator;

public class _008_UnaryAndBinaryOperatorDemo {

    public static void main(String[] args) {

        UnaryOperator<Integer> square = n -> n * n;

        UnaryOperator<String> uppercase = s -> s.toUpperCase();

        BinaryOperator<Integer> add = (a, b) -> a + b;

        BinaryOperator<Integer> multiply = (a, b) -> a * b;

        System.out.println(square.apply(5));

        System.out.println(uppercase.apply("java"));

        System.out.println(add.apply(10, 20));

        System.out.println(multiply.apply(10, 20));
    }
}