package com.testable.javatesting.functional;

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
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ApiJourneyTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private UserAccountRepository users;
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private ObjectMapper mapper;

    @BeforeEach
    void seed() {
        UserAccount manager = new UserAccount();
        manager.setUsername("fn-manager");
        manager.setPasswordHash(encoder.encode("local-test"));
        manager.setRole(Role.MANAGER);
        manager.setActive(true);
        users.save(manager);
    }

    @Test
    void createProjectThenTaskThenList() throws Exception {
        MvcResult created = mvc.perform(post("/api/projects")
                        .with(httpBasic("fn-manager", "local-test"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Roadmap\",\"description\":\"Q3\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Roadmap"))
                .andReturn();
        JsonNode project = mapper.readTree(created.getResponse().getContentAsString());
        long projectId = project.get("id").asLong();

        mvc.perform(post("/api/projects/" + projectId + "/tasks")
                        .with(httpBasic("fn-manager", "local-test"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Design schema\",\"storyPoints\":5,\"priority\":2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Design schema"));

        mvc.perform(get("/api/projects/" + projectId + "/tasks")
                        .with(httpBasic("fn-manager", "local-test")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("OPEN"));

        mvc.perform(get("/api/projects/" + projectId)
                        .with(httpBasic("fn-manager", "local-test")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(projectId));

        assertThat(projectId).isPositive();
    }

    @Test
    void invalidTaskTitleIsRejected() throws Exception {
        MvcResult created = mvc.perform(post("/api/projects")
                        .with(httpBasic("fn-manager", "local-test"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Board\",\"description\":\"\"}"))
                .andExpect(status().isOk())
                .andReturn();
        long projectId = mapper.readTree(created.getResponse().getContentAsString()).get("id").asLong();
        mvc.perform(post("/api/projects/" + projectId + "/tasks")
                        .with(httpBasic("fn-manager", "local-test"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\",\"storyPoints\":1,\"priority\":3}"))
                .andExpect(status().isBadRequest());
    }
}
