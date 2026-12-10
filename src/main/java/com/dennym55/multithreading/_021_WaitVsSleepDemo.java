package com.dennym55.multithreading;

public class _021_WaitVsSleepDemo {

    static final Object lock = new Object();

    public static void main(String[] args) {

        Runnable task = () -> {
            synchronized (lock) {
                String name = Thread.currentThread().getName();

                System.out.println(name + " acquired lock");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println(name + " finished");
            }
        };

        new Thread(task, "T1").start();
        new Thread(task, "T2").start();
    }
}