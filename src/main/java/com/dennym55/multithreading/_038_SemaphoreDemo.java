package com.dennym55.multithreading;

import java.util.concurrent.Semaphore;

public class _038_SemaphoreDemo {

    static final Semaphore semaphore = new Semaphore(3);

    public static void main(String[] args) {

        Runnable task = () -> {
            String name = Thread.currentThread().getName();

            try {
                semaphore.acquire();

                try {
                    System.out.println(name + " entered");

                    Thread.sleep(2000);

                    System.out.println(name + " leaving");
                } finally {
                    semaphore.release();
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        for (int i = 1; i <= 5; i++) {
            new Thread(task, "User-" + i).start();
        }
    }
}