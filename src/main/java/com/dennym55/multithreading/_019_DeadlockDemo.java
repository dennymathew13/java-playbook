package com.dennym55.multithreading;

public class _019_DeadlockDemo {

    static final Object lockA = new Object();
    static final Object lockB = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("T1 acquired A");
                pause();

                synchronized (lockB) {
                    System.out.println("T1 acquired B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("T2 acquired B");
                pause();

                synchronized (lockA) {
                    System.out.println("T2 acquired A");
                }
            }
        });

        t1.start();
        t2.start();
    }

    static void pause() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}