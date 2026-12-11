package com.dennym55.streams;

import java.util.function.BiPredicate;
import java.util.function.BiFunction;
import java.util.function.BiConsumer;

public class _009_BiFunctionalInterfacesDemo {

    public static void main(String[] args) {

        BiPredicate<String, Integer> checkLength =
                (s, n) -> s.length() == n;

        BiFunction<String, Integer, String> repeat =
                (s, n) -> s.repeat(n);

        BiConsumer<String, Integer> print =
                (name, age) -> System.out.println(name + " : " + age);

        System.out.println(checkLength.test("Java", 4));

        System.out.println(repeat.apply("Java ", 3));

        print.accept("Denny", 36);
    }
}