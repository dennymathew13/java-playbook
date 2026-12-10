package com.dennym55.multithreading;

public class _006_ThreadControlDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Worker started");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            Thread.yield();

            System.out.println("Worker finished");
        });

        t1.start();

        System.out.println("Main waiting");
        t1.join();

        System.out.println("Main finished");
    }
}