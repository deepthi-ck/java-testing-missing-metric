package com.testable.javatesting.utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Memory Management: streams and bounded collections instead of allocating huge arrays in loops.
 */
public final class BoundedProcessor {

    private BoundedProcessor() {
    }

    public static List<String> streamRows(String payload, int maxRows) throws IOException {
        List<String> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new StringReader(payload))) {
            String line;
            while ((line = reader.readLine()) != null && rows.size() < maxRows) {
                if (!line.isBlank()) {
                    rows.add(line.strip());
                }
            }
        }
        return rows;
    }

    public static <T, R> List<R> boundedMap(List<T> input, int max, Function<T, R> mapper) {
        List<R> out = new ArrayList<>();
        int limit = Math.min(input.size(), max);
        for (int i = 0; i < limit; i++) {
            out.add(mapper.apply(input.get(i)));
        }
        return out;
    }
}
