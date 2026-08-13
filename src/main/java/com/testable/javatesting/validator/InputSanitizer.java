package com.testable.javatesting.validator;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class InputSanitizer {

    public String sanitizeText(String raw) {
        if (raw == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "missing text");
        }
        String trimmed = raw.strip();
        if (trimmed.isEmpty() || trimmed.length() > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid text");
        }
        if (trimmed.contains("<") || trimmed.contains(">")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "markup not allowed");
        }
        return trimmed;
    }
}
