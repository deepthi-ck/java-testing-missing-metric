package com.testable.javatesting.service;

import com.testable.javatesting.concurrency.WorkQueue;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final WorkQueue queue;

    public NotificationService(WorkQueue queue) {
        this.queue = queue;
    }

    public void submit(String message) {
        queue.submit(message);
    }

    public List<String> drain(int max) {
        return queue.drain(max);
    }
}
