package com.dennym55.multithreading;

import java.util.concurrent.CompletableFuture;

public class _032_CompletableFutureDemo {

    public static void main(String[] args) {

        CompletableFuture<String> product =
                CompletableFuture.supplyAsync(() -> {
                    pause(2000);
                    return "Laptop";
                });

        CompletableFuture<Integer> price =
                CompletableFuture.supplyAsync(() -> {
                    pause(3000);
                    return 50000;
                });

        CompletableFuture<String> result =
                product.thenCombine(price,
                        (p, cost) -> p + ": Rs." + cost);

        System.out.println(result.join());
    }

    static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}