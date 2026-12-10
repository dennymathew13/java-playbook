package com.dennym55.multithreading;

import java.util.concurrent.*;

public class _030_RunnableVsCallableDemo {

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Runnable runnable = () -> {
            System.out.println("Performing work");
        };

        Callable<Integer> callable = () -> {
            return 10 + 20;
        };

        Future<?> f1 = executor.submit(runnable);
        Future<Integer> f2 = executor.submit(callable);

        System.out.println("Runnable: " + f1.get());
        System.out.println("Callable: " + f2.get());

        executor.shutdown();
    }
}