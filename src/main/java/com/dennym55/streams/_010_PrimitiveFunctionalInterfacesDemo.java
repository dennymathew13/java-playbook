package com.dennym55.streams;

import java.util.function.*;

public class _010_PrimitiveFunctionalInterfacesDemo {

    public static void main(String[] args) {

        IntPredicate isEven = n -> n % 2 == 0;

        IntFunction<String> convert = n -> "Number: " + n;

        IntConsumer print = n -> System.out.println(n);

        IntSupplier supply = () -> 100;

        IntUnaryOperator square = n -> n * n;

        IntBinaryOperator add = (a, b) -> a + b;

        ToIntFunction<String> length = s -> s.length();

        System.out.println(isEven.test(10));

        System.out.println(convert.apply(20));

        print.accept(30);

        System.out.println(supply.getAsInt());

        System.out.println(square.applyAsInt(5));

        System.out.println(add.applyAsInt(10, 20));

        System.out.println(length.applyAsInt("Java"));
    }
}