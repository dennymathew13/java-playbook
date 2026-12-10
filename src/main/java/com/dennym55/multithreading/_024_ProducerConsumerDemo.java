package com.dennym55.multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class _024_ProducerConsumerDemo {

    static final Queue<Integer> queue = new LinkedList<>();
    static final int CAPACITY = 2;

    static synchronized void produce(int value)
            throws InterruptedException {

        while (queue.size() == CAPACITY) {
            _024_ProducerConsumerDemo.class.wait();
        }

        queue.add(value);
        System.out.println("Produced: " + value);

        _024_ProducerConsumerDemo.class.notifyAll();
    }

    static synchronized void consume()
            throws InterruptedException {

        while (queue.isEmpty()) {
            _024_ProducerConsumerDemo.class.wait();
        }

        int value = queue.remove();
        System.out.println("Consumed: " + value);

        _024_ProducerConsumerDemo.class.notifyAll();
    }

    public static void main(String[] args) {

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}