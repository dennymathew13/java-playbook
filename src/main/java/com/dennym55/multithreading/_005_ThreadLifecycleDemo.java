package com.dennym55.multithreading;

public class _005_ThreadLifecycleDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println(t1.getState());

        t1.start();
        System.out.println(t1.getState());

        Thread.sleep(100);
        System.out.println(t1.getState());

        t1.join();
        System.out.println(t1.getState());
    }
}