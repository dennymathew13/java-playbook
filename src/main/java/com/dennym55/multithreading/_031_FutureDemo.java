package com.dennym55.multithreading;

import java.util.concurrent.*;

public class _031_FutureDemo {

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            Thread.sleep(3000);
            return 5000;
        });

        System.out.println("Request submitted");
        System.out.println("Completed: " + future.isDone());

        System.out.println("Balance: " + future.get());

        System.out.println("Completed: " + future.isDone());

        executor.shutdown();
    }
}