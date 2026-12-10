package com.dennym55.multithreading;

public class _036_ThreadLocalDemo {

    static final ThreadLocal<String> user =
            new ThreadLocal<>();

    static void processRequest(String name) {
        try {
            user.set(name);

            System.out.println(
                    Thread.currentThread().getName()
                            + ": " + user.get()
            );
        } finally {
            user.remove();
        }
    }

    public static void main(String[] args) {

        Thread t1 = new Thread(
                () -> processRequest("Denny"), "T1"
        );

        Thread t2 = new Thread(
                () -> processRequest("John"), "T2"
        );

        t1.start();
        t2.start();
    }
}