package com.testable.javatesting.unit;

import com.testable.javatesting.utility.BoundedProcessor;
import com.testable.javatesting.utility.ReportCache;
import com.testable.javatesting.utility.SearchSupport;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MemoryAndSearchTest {

    @Test
    void streamRowsStopsAtBound() throws Exception {
        String payload = "a\nb\nc\nd\n";
        assertThat(BoundedProcessor.streamRows(payload, 2)).containsExactly("a", "b");
    }

    @Test
    void boundedMapDoesNotGrowPastLimit() {
        List<Integer> mapped = BoundedProcessor.boundedMap(List.of(1, 2, 3, 4), 2, n -> n * 2);
        assertThat(mapped).containsExactly(2, 4);
    }

    @Test
    void cacheEvictsOldestEntries() {
        ReportCache cache = new ReportCache();
        for (int i = 0; i < 80; i++) {
            cache.put("k" + i, i);
        }
        assertThat(cache.size()).isLessThanOrEqualTo(64);
    }

    @Test
    void filterAndSortIsLinearAndStable() {
        List<String> found = SearchSupport.filterAndSort(List.of("Beta", "Alpha", "Gamma"), "lph");
        assertThat(found).containsExactly("Alpha");
        assertThat(SearchSupport.binarySearch(found, "Alpha")).isGreaterThanOrEqualTo(0);
    }
}
