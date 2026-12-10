package com.dennym55.multithreading;

public class _004_StartVsRunDemo {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println(
                    Thread.currentThread().getName()
            );
        }, "Worker");

        t1.run();
        t1.start();
    }
}