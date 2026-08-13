package com.testable.javatesting.controller;

import com.testable.javatesting.service.NotificationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final NotificationService notifications;

    public AdminController(NotificationService notifications) {
        this.notifications = notifications;
    }

    @GetMapping("/notifications")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, List<String>> notifications() {
        return Map.of("events", notifications.drain(50));
    }
}
