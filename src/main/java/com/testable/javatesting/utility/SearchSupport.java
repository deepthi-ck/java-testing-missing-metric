package com.testable.javatesting.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Linear search and sort used by reporting. Nested loop depth is 1 (no 3-level nesting).
 */
public final class SearchSupport {

    private SearchSupport() {
    }

    public static List<String> filterAndSort(List<String> titles, String query) {
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        List<String> matches = new ArrayList<>();
        for (String title : titles) {
            if (title != null && title.toLowerCase(Locale.ROOT).contains(needle)) {
                matches.add(title);
            }
        }
        matches.sort(Comparator.naturalOrder());
        return Collections.unmodifiableList(matches);
    }

    public static int binarySearch(List<String> sorted, String target) {
        return Collections.binarySearch(sorted, target);
    }
}
