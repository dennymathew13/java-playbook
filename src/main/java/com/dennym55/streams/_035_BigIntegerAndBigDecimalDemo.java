package com.dennym55.streams;

import java.math.BigInteger;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.IntStream;

public class _035_BigIntegerAndBigDecimalDemo {

    public static void main(String[] args) {

        // Calculate factorial of 30
        BigInteger factorial = IntStream.rangeClosed(1, 30)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);

        System.out.println(factorial);

        // Floating-point precision problem
        System.out.println(0.1 + 0.2);

        // Precise decimal calculation
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");

        System.out.println(a.add(b));

        // Calculate total transaction amount
        List<BigDecimal> amounts = List.of(
                new BigDecimal("100.50"),
                new BigDecimal("200.25"),
                new BigDecimal("300.75")
        );

        BigDecimal total = amounts.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(total);
    }
}