package com.dennym55.multithreading;

public class _011_ThreadSafetyDemo {

    public static void main(String[] args) {

        Runnable task = () -> {
            int count = 0;

            for (int i = 0; i < 100000; i++) {
                count++;
            }

            System.out.println(
                    Thread.currentThread().getName()
                            + ": " + count
            );
        };

        Thread t1 = new Thread(task, "Worker-A");
        Thread t2 = new Thread(task, "Worker-B");

        t1.start();
        t2.start();
    }
}