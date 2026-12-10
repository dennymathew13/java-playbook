package com.dennym55.multithreading;

import java.util.concurrent.locks.ReentrantLock;

public class _023_ReentrantLockDemo {

    static int count = 0;

    static final ReentrantLock lock = new ReentrantLock();

    static void increment() {
        lock.lock();

        try {
            count++;
        } finally {
            lock.unlock();
        }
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