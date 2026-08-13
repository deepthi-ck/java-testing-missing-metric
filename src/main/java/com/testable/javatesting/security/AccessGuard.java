package com.testable.javatesting.security;

import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.UserAccount;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

@Component
public class AccessGuard {

    public void requireActive(UserAccount user) {
        if (user == null || !user.isActive()) {
            throw new AccessDeniedException("inactive user");
        }
    }

    public boolean canManageProject(UserAccount user, Long ownerId) {
        requireActive(user);
        if (user.getRole() == Role.ADMIN) {
            return true;
        }
        return user.getRole() == Role.MANAGER && user.getId().equals(ownerId);
    }

    public void assertCanManageProject(UserAccount user, Long ownerId) {
        if (!canManageProject(user, ownerId)) {
            throw new AccessDeniedException("not allowed to manage this project");
        }
    }
}
