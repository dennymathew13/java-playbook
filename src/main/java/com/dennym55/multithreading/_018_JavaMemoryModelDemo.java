package com.dennym55.multithreading;

public class _018_JavaMemoryModelDemo {

    static int data = 0;
    static volatile boolean ready = false;

    public static void main(String[] args) {

        Thread writer = new Thread(() -> {
            data = 100;
            ready = true;
        });

        Thread reader = new Thread(() -> {
            while (!ready) {
                Thread.onSpinWait();
            }

            System.out.println(data);
        });

        reader.start();
        writer.start();
    }
}