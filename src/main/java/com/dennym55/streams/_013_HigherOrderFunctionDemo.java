package com.dennym55.streams;

import java.util.function.Function;
import java.util.function.Predicate;

public class _013_HigherOrderFunctionDemo {

    public static void main(String[] args) {

        Predicate<Integer> greaterThan10 = greaterThan(10);

        Predicate<Integer> greaterThan50 = greaterThan(50);

        System.out.println(greaterThan10.test(20));

        System.out.println(greaterThan50.test(20));

        // Function composition

        Function<Integer, Integer> doubleValue = n -> n * 2;

        Function<Integer, Integer> square = n -> n * n;

        Function<Integer, Integer> combined = doubleValue.andThen(square);

        System.out.println(combined.apply(5));
    }

    static Predicate<Integer> greaterThan(int limit) {

        return n -> n > limit;
    }
}