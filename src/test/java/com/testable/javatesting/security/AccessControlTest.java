package com.testable.javatesting.security;

import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.repository.UserAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AccessControlTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private UserAccountRepository users;
    @Autowired
    private PasswordEncoder encoder;

    @BeforeEach
    void seedUsers() {
        users.save(account("sec-admin", Role.ADMIN));
        users.save(account("sec-member", Role.MEMBER));
    }

    @Test
    void healthIsPublic() throws Exception {
        mvc.perform(get("/health")).andExpect(status().isOk());
    }

    @Test
    void projectsRequireAuthentication() throws Exception {
        mvc.perform(get("/api/projects/1")).andExpect(status().isUnauthorized());
    }

    @Test
    void memberCannotCallAdminEndpoints() throws Exception {
        mvc.perform(get("/api/admin/notifications").with(httpBasic("sec-member", "local-test")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCanCallAdminEndpoints() throws Exception {
        mvc.perform(get("/api/admin/notifications").with(httpBasic("sec-admin", "local-test")))
                .andExpect(status().isOk());
    }

    @Test
    void authenticatedMemberCanCreateOwnProject() throws Exception {
        String body = "{\"name\":\"Member Board\",\"description\":\"x\"}";
        mvc.perform(post("/api/projects")
                        .with(httpBasic("sec-member", "local-test"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk());
    }

    private UserAccount account(String username, Role role) {
        UserAccount user = new UserAccount();
        user.setUsername(username);
        user.setPasswordHash(encoder.encode("local-test"));
        user.setRole(role);
        user.setActive(true);
        return user;
    }
}
