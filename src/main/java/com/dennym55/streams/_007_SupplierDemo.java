package com.dennym55.streams;

import java.util.function.Supplier;

public class _007_SupplierDemo {

    public static void main(String[] args) {

        Supplier<String> message = () -> "Hello Java";

        Supplier<Integer> number = () -> 100;

        Supplier<Double> random = () -> Math.random();

        System.out.println(message.get());

        System.out.println(number.get());

        System.out.println(random.get());
    }
}