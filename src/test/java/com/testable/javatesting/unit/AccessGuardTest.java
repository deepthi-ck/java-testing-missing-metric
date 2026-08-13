package com.testable.javatesting.unit;

import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.security.AccessGuard;
import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccessGuardTest {

    private final AccessGuard guard = new AccessGuard();

    @Test
    void adminCanManageAnyProject() {
        UserAccount admin = user(1L, Role.ADMIN, true);
        assertThat(guard.canManageProject(admin, 99L)).isTrue();
    }

    @Test
    void managerCanManageOwnProjectOnly() {
        UserAccount manager = user(7L, Role.MANAGER, true);
        assertThat(guard.canManageProject(manager, 7L)).isTrue();
        assertThatThrownBy(() -> guard.assertCanManageProject(manager, 8L))
                .isInstanceOf(AccessDeniedException.class);
    }

    @Test
    void memberCannotManageProjects() {
        UserAccount member = user(3L, Role.MEMBER, true);
        assertThat(guard.canManageProject(member, 3L)).isFalse();
    }

    @Test
    void inactiveUsersAreRejected() {
        UserAccount inactive = user(1L, Role.ADMIN, false);
        assertThatThrownBy(() -> guard.requireActive(inactive))
                .isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> guard.requireActive(null))
                .isInstanceOf(AccessDeniedException.class);
    }

    private static UserAccount user(Long id, Role role, boolean active) {
        UserAccount account = new UserAccount();
        account.setId(id);
        account.setRole(role);
        account.setActive(active);
        return account;
    }
}
