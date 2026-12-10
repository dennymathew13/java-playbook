package com.dennym55.multithreading;

public class _014_ObjectVsClassLockDemo {

    synchronized void work() {
        System.out.println(
                Thread.currentThread().getName() + " started"
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
                Thread.currentThread().getName() + " finished"
        );
    }

    public static void main(String[] args) {

        var obj1 = new _014_ObjectVsClassLockDemo();
        var obj2 = new _014_ObjectVsClassLockDemo();

        Thread t1 = new Thread(obj1::work, "T1");
        Thread t2 = new Thread(obj2::work, "T2");

        t1.start();
        t2.start();
    }
}