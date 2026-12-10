package com.dennym55.multithreading;

public class _022_ObjectMonitorDemo {

    static final Object lockA = new Object();
    static final Object lockB = new Object();

    public static void main(String[] args)
            throws InterruptedException {

        synchronized (lockA) {

            System.out.println("Acquired lock A");

            lockB.wait(1000);
        }
    }
}