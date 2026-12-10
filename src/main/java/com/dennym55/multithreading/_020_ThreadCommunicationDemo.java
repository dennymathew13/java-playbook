package com.dennym55.multithreading;

public class _020_ThreadCommunicationDemo {

    static final Object lock = new Object();
    static boolean foodReady = false;

    public static void main(String[] args) {

        Thread customer = new Thread(() -> {
            synchronized (lock) {
                while (!foodReady) {
                    try {
                        System.out.println("Waiting for food");
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("Eating food");
            }
        });

        Thread chef = new Thread(() -> {
            synchronized (lock) {
                foodReady = true;
                System.out.println("Food is ready");
                lock.notifyAll();
            }
        });

        customer.start();
        chef.start();
    }
}