package com.dennym55.streams;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class _045_FunctionalThreadsDemo {

    public static void main(String[] args) throws Exception {

        // Runnable using lambda
        Runnable task = () -> System.out.println("Task executed");

        Thread thread = new Thread(task);
        thread.start();
        thread.join();

        // Create multiple Callable tasks using Streams
        List<Callable<Integer>> tasks = IntStream.rangeClosed(1, 5)
                .mapToObj(n -> (Callable<Integer>) () -> n * n)
                .toList();

        // Execute tasks using a thread pool
        try (var executor = Executors.newFixedThreadPool(3)) {

            var futures = executor.invokeAll(tasks);

            for (var future : futures) {
                System.out.println(future.get());
            }
        }
    }
}