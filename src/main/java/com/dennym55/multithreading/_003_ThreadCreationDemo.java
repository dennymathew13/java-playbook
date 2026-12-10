package com.dennym55.multithreading;

public class _003_ThreadCreationDemo {

    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("Using Thread");
        }
    }

    static class MyTask implements Runnable {
        @Override
        public void run() {
            System.out.println("Using Runnable");
        }
    }

    static void main(String[] args) {

        MyThread t1 = new MyThread();
        t1.start();

        Thread t2 = new Thread(new MyTask());
        t2.start();
    }
}