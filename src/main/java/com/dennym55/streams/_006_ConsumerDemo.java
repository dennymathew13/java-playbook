package com.dennym55.streams;

import java.util.function.Consumer;

public class _006_ConsumerDemo {

    public static void main(String[] args) {

        Consumer<String> print = s -> System.out.println(s);

        Consumer<String> printUpperCase =
                s -> System.out.println(s.toUpperCase());

        print.accept("Java");

        printUpperCase.accept("Spring");

        print.andThen(printUpperCase).accept("Hibernate");
    }
}