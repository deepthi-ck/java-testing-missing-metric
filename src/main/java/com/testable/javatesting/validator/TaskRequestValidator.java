package com.testable.javatesting.validator;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class TaskRequestValidator {

    public void validateTitle(String title) {
        if (title == null || title.isBlank() || title.length() > 200) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid title");
        }
    }

    public void validatePriority(int priority) {
        if (priority < 1 || priority > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "priority out of range");
        }
    }
}
