package com.dennym55.multithreading;

import java.util.concurrent.*;

public class _029_ExecuteVsSubmitDemo {

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        executor.execute(new Runnable() {
            @Override
            public void run() {
                System.out.println("Executing task");
            }
        });

        Future<Integer> future = executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return 10 + 20;
            }
        });

        System.out.println("Result: " + future.get());

        executor.shutdown();
    }
}