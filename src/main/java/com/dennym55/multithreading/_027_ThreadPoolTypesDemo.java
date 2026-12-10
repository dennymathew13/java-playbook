package com.dennym55.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _027_ThreadPoolTypesDemo {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 4; i++) {
            int taskId = i;

            executor.execute(() -> {
                System.out.println("Started: " + taskId);

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("Finished: " + taskId);
            });
        }

        executor.shutdown();
    }
}