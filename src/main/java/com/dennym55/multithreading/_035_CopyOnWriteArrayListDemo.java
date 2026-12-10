package com.dennym55.multithreading;

import java.util.concurrent.CopyOnWriteArrayList;

public class _035_CopyOnWriteArrayListDemo {

    public static void main(String[] args) {

        var list = new CopyOnWriteArrayList<String>();

        list.add("A");
        list.add("B");
        list.add("C");

        var iterator = list.iterator();

        list.add("D");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Current list: " + list);
    }
}