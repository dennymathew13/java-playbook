package com.dennym55.streams;

import java.util.function.*;

public class _011_MethodReferenceDemo {

    public static void main(String[] args) {

        // 1. Static method reference
        Function<String, Integer> parse = Integer::parseInt;

        // 2. Instance method of a specific object
        Consumer<String> print = System.out::println;

        // 3. Instance method of an arbitrary object
        Function<String, Integer> length = String::length;

        // 4. Constructor reference
        Supplier<StringBuilder> create = StringBuilder::new;

        System.out.println(parse.apply("100"));

        print.accept("Hello Java");

        System.out.println(length.apply("Spring"));

        StringBuilder builder = create.get();

        builder.append("Hibernate");

        System.out.println(builder);
    }
}