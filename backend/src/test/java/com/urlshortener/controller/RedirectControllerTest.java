package com.urlshortener.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class RedirectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void setUp() {
        jdbc.execute("DELETE FROM clicks");
        jdbc.execute("DELETE FROM links");
        jdbc.execute("INSERT INTO links (id, slug, target_url) VALUES (1, 'test-link', 'https://example.com/target')");
    }

    @Test
    void redirectsWithStatus302() throws Exception {
        mockMvc.perform(get("/test-link"))
                .andExpect(status().is(302))
                .andExpect(header().string("Location", "https://example.com/target"));
    }

    @Test
    void recordsClickInDatabase() throws Exception {
        mockMvc.perform(get("/test-link"));

        Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM clicks WHERE link_id = 1", Integer.class);
        assertEquals(1, count);
    }

    @Test
    void capturesUserAgentHeader() throws Exception {
        mockMvc.perform(get("/test-link").header("User-Agent", "TestBot/1.0"));

        String ua = jdbc.queryForObject(
                "SELECT user_agent FROM clicks WHERE link_id = 1", String.class);
        assertEquals("TestBot/1.0", ua);
    }

    @Test
    void returns404ForUnknownSlug() throws Exception {
        mockMvc.perform(get("/nonexistent"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.ok").value(false))
                .andExpect(jsonPath("$.error.code").value("NOT_FOUND"));
    }

    @Test
    void doesNotConflictWithApiRoutes() throws Exception {
        mockMvc.perform(get("/api/v1/links"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(true));
    }
}
