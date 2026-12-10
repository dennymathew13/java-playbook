package com.dennym55.multithreading;

public class _002_ConcurrencyDemo {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++)
                System.out.println("Task A: " + i);
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++)
                System.out.println("Task B: " + i);
        });

        t1.start();
        t2.start();
        System.out.println(
                Runtime.getRuntime().availableProcessors()
        );
    }
}