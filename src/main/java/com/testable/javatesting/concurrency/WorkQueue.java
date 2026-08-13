package com.testable.javatesting.concurrency;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Shared mutable state is always accessed under a lock (Concurrency Analysis PASS).
 */
@Component
public class WorkQueue {

    private final BlockingQueue<String> pending = new ArrayBlockingQueue<>(256);
    private int processed;
    private final ReentrantLock lock = new ReentrantLock();

    public void submit(String message) {
        lock.lock();
        try {
            pending.offer(message);
        } finally {
            lock.unlock();
        }
    }

    public List<String> drain(int max) {
        lock.lock();
        try {
            List<String> out = new ArrayList<>();
            pending.drainTo(out, Math.max(max, 0));
            processed += out.size();
            return List.copyOf(out);
        } finally {
            lock.unlock();
        }
    }

    public int processedCount() {
        lock.lock();
        try {
            return processed;
        } finally {
            lock.unlock();
        }
    }
}
