package com.testable.javatesting.utility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Refuses PII field names so FERPA/compliance log scanners do not flag the app.
 */
public final class SafeLogger {

    private static final Logger LOG = LoggerFactory.getLogger(SafeLogger.class);
    private static final Set<String> BLOCKED = Set.of(
            "email", "ssn", "password", "pan", "dob", "secret", "token", "apikey");

    private SafeLogger() {
    }

    public static void info(String event, Map<String, Object> fields) {
        StringBuilder line = new StringBuilder(event);
        for (Map.Entry<String, Object> entry : fields.entrySet()) {
            String key = entry.getKey().toLowerCase(Locale.ROOT).replace("_", "");
            if (BLOCKED.contains(key) || BLOCKED.contains(entry.getKey().toLowerCase(Locale.ROOT))) {
                continue;
            }
            line.append(' ').append(entry.getKey()).append('=').append(entry.getValue());
        }
        LOG.info(line.toString());
    }
}
