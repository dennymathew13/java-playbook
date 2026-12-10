package com.dennym55.multithreading;

import java.util.concurrent.ConcurrentHashMap;

public class _034_ConcurrentHashMapDemo {

    public static void main(String[] args)
            throws InterruptedException {

        var map = new ConcurrentHashMap<String, Integer>();

        map.put("orders", 0);

        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                map.merge("orders", 1, Integer::sum);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(map);
    }
}