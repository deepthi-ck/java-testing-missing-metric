package com.testable.javatesting.unit;

import com.testable.javatesting.validator.InputSanitizer;
import com.testable.javatesting.validator.TaskRequestValidator;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidationTest {

    private final InputSanitizer sanitizer = new InputSanitizer();
    private final TaskRequestValidator validator = new TaskRequestValidator();

    @Test
    void sanitizerRejectsMarkupAndEmptyText() {
        assertThat(sanitizer.sanitizeText(" backlog ")).isEqualTo("backlog");
        assertThatThrownBy(() -> sanitizer.sanitizeText("<script>"))
                .isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> sanitizer.sanitizeText("  "))
                .isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> sanitizer.sanitizeText(null))
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void taskValidatorEnforcesTitleAndPriorityBounds() {
        validator.validateTitle("Ship login");
        validator.validatePriority(3);
        assertThatThrownBy(() -> validator.validateTitle(""))
                .isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> validator.validatePriority(0))
                .isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> validator.validatePriority(9))
                .isInstanceOf(ResponseStatusException.class);
    }
}
