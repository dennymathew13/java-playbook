package com.dennym55.multithreading;

import java.util.List;
import java.util.concurrent.ForkJoinPool;

public class _039_ForkJoinPoolDemo {

    public static void main(String[] args) {

        List<Integer> numbers =
                List.of(1, 2, 3, 4, 5, 6);

        int sum = numbers.parallelStream()
                .mapToInt(n -> {
                    System.out.println(
                            n + " : " +
                                    Thread.currentThread().getName()
                    );

                    return n;
                })
                .sum();

        System.out.println("Sum: " + sum);

        System.out.println("Pool parallelism: " +
                ForkJoinPool.commonPool().getParallelism());
    }
}