package com.dennym55.streams;

import java.util.function.Predicate;

public class _004_PredicateDemo {
    public static void main() {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isGreaterThanTen = n -> n > 10;
        System.out.println("Is even: " + isEven.test(5));
        System.out.println("Is greater than ten: " + isGreaterThanTen.test(5));
        System.out.println("Is even and greater than ten: " + isEven.and(isGreaterThanTen).test(5));
        System.out.println("Is even or greater than ten: " + isEven.or(isGreaterThanTen).test(5));
        System.out.println("Is not even: " + isEven.negate().test(5));
    }
}
