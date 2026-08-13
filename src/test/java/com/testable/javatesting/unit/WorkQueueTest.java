package com.testable.javatesting.unit;

import com.testable.javatesting.concurrency.WorkQueue;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

class WorkQueueTest {

    @Test
    void concurrentSubmitIsSerializedByLock() throws Exception {
        WorkQueue queue = new WorkQueue();
        int workers = 8;
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(workers);
        ExecutorService pool = Executors.newFixedThreadPool(workers);
        try {
            for (int i = 0; i < workers; i++) {
                int n = i;
                pool.submit(() -> {
                    start.await();
                    queue.submit("m" + n);
                    done.countDown();
                    return null;
                });
            }
            start.countDown();
            done.await();
            List<String> drained = new ArrayList<>(queue.drain(workers));
            assertThat(drained).hasSize(workers);
            assertThat(queue.processedCount()).isEqualTo(workers);
        } finally {
            pool.shutdownNow();
        }
    }
}
