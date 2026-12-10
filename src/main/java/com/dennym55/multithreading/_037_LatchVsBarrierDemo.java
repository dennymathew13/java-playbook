package com.dennym55.multithreading;

import java.util.concurrent.*;

public class _037_LatchVsBarrierDemo {

    public static void main(String[] args)
            throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(3);

        Runnable task = () -> {
            System.out.println("Service initialized");
            latch.countDown();
        };

        new Thread(task).start();
        new Thread(task).start();
        new Thread(task).start();

        latch.await();

        System.out.println("Server started");
    }
}