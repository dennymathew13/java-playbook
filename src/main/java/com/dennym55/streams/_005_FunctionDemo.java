package com.dennym55.streams;

import java.util.function.Function;

public class _005_FunctionDemo {

    public static void main(String[] args) {

        Function<String, Integer> length = s -> s.length();

        Function<Integer, Integer> square = n -> n * n;

        System.out.println(length.apply("Java"));

        System.out.println(square.apply(5));

        System.out.println(length.andThen(square).apply("Java"));

        System.out.println(square.compose(length).apply("Java"));
    }
}