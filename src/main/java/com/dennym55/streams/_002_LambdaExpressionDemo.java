package com.dennym55.streams;

public class _002_LambdaExpressionDemo {
    static void main() {
        Runnable task1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello, World!");
            }
        };

        Runnable task2 = () -> System.out.println("Hello, World!");

    }
}
