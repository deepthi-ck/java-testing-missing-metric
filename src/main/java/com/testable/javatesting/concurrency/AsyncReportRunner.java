package com.testable.javatesting.concurrency;

import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class AsyncReportRunner {

    private final ExecutorService pool = Executors.newFixedThreadPool(2);

    public CompletableFuture<Integer> summarize(int[] values) {
        return CompletableFuture.supplyAsync(() -> {
            int total = 0;
            for (int value : values) {
                total += value;
            }
            return total;
        }, pool);
    }

    @PreDestroy
    public void shutdown() {
        pool.shutdown();
    }
}
