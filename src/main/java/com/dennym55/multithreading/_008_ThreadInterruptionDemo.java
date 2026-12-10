package com.dennym55.multithreading;

public class _008_ThreadInterruptionDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            try {
                System.out.println("Download started");
                Thread.sleep(10000);
                System.out.println("Download completed");
            } catch (InterruptedException e) {
                System.out.println("Download cancelled");
                Thread.currentThread().interrupt();
            }
        });

        t1.start();

        Thread.sleep(2000);
        t1.interrupt();
    }
}