package com.dennym55.multithreading;

import java.util.concurrent.Executors;

public class _040_VirtualThreadDemo {

    public static void main(String[] args) {

        try (var executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 5; i++) {

                int taskId = i;

                executor.submit(() -> {
                    System.out.println(
                            "Task " + taskId
                                    + " | Virtual: "
                                    + Thread.currentThread().isVirtual()
                    );

                    Thread.sleep(2000);

                    return taskId;
                });
            }
        }

        System.out.println("All tasks completed");
    }
}