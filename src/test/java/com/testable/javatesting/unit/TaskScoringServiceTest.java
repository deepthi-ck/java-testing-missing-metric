package com.testable.javatesting.unit;

import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.service.TaskScoringService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TaskScoringServiceTest {

    private final TaskScoringService scoring = new TaskScoringService();

    @Test
    void emptyBacklogIsZeroRisk() {
        assertThat(scoring.backlogRisk(null)).isZero();
        assertThat(scoring.backlogRisk(List.of())).isZero();
    }

    @Test
    void openAndBlockedTasksIncreaseRisk() {
        TaskItem open = task("OPEN", 8, 3);
        TaskItem blocked = task("BLOCKED", 1, 1);
        int risk = scoring.backlogRisk(List.of(open, blocked));
        assertThat(risk).isEqualTo(8 + 5 + 2);
    }

    @Test
    void riskIsCappedAtOneHundred() {
        TaskItem huge = task("OPEN", 200, 1);
        assertThat(scoring.backlogRisk(List.of(huge))).isEqualTo(100);
    }

    @Test
    void slaBandsCoverAllDecisionOutcomes() {
        assertThat(scoring.slaBand(80, true, false)).isEqualTo("P1");
        assertThat(scoring.slaBand(50, false, false)).isEqualTo("P2");
        assertThat(scoring.slaBand(10, false, true)).isEqualTo("P2");
        assertThat(scoring.slaBand(20, false, false)).isEqualTo("P3");
        assertThat(scoring.slaBand(0, false, false)).isEqualTo("P4");
    }

    private static TaskItem task(String status, int points, int priority) {
        TaskItem item = new TaskItem();
        item.setStatus(status);
        item.setStoryPoints(points);
        item.setPriority(priority);
        return item;
    }
}
