package com.dennym55.multithreading;

public class _015_VolatileDemo {

    static volatile boolean running = true;

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Worker started");

            while (running) {
                // Performing work
            }

            System.out.println("Worker stopped");
        });

        t1.start();

        Thread.sleep(2000);

        running = false;
        System.out.println("Main requested stop");
    }
}