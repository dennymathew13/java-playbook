package com.dennym55.multithreading;

public class _001_MainThreadDemo {
    static void main() {
        Thread t=Thread.currentThread();
        System.out.println("Current thread: "+t.getName());
    }
}
