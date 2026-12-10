package com.dennym55.multithreading;

public class _013_SynchronizedBlockDemo {

    private int count = 0;

    void increment() {
        synchronized (this) {
            count++;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        var counter = new _013_SynchronizedBlockDemo();

        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(counter.count);
    }
}