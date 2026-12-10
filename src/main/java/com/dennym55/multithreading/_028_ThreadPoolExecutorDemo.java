package com.dennym55.multithreading;

import java.util.concurrent.*;

public class _028_ThreadPoolExecutorDemo {

    public static void main(String[] args) {

        ThreadPoolExecutor executor =
                new ThreadPoolExecutor(
                        2,
                        4,
                        60,
                        TimeUnit.SECONDS,
                        new ArrayBlockingQueue<>(2)
                );

        for (int i = 1; i <= 7; i++) {

            int taskId = i;

            try {
                executor.execute(() -> {
                    System.out.println("Started: " + taskId);

                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            } catch (RejectedExecutionException e) {
                System.out.println("Rejected: " + taskId);
            }
        }

        executor.shutdown();
    }
}