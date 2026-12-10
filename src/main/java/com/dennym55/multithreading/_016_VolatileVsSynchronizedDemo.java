package com.dennym55.multithreading;

public class _016_VolatileVsSynchronizedDemo {

    static volatile int count = 0;

    static void increment() {
        count++;
    }

    public static void main(String[] args)
            throws InterruptedException {

        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count);
    }
}