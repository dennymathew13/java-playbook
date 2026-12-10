package com.dennym55.multithreading;

public class _007_DaemonThreadDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            while (true) {
                System.out.println("Background work");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        t1.setDaemon(true);
        t1.start();

        Thread.sleep(3000);

        System.out.println("Main finished");
    }
}