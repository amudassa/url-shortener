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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AnalyticsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void setUp() {
        jdbc.execute("DELETE FROM clicks");
        jdbc.execute("DELETE FROM links");
        jdbc.execute("INSERT INTO links (id, slug, target_url) VALUES (1, 'analytics-test', 'https://example.com')");

        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-08 10:00:00', 'Chrome')");
        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-08 14:00:00', 'Firefox')");
        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-08 18:00:00', 'Safari')");
        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-09 09:00:00', 'Chrome')");
        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-09 15:00:00', 'Firefox')");
        jdbc.execute("INSERT INTO clicks (link_id, clicked_at, user_agent) VALUES (1, '2026-02-10 11:00:00', 'Chrome')");
    }

    @Test
    void returnsCorrectTotalClickCount() throws Exception {
        mockMvc.perform(get("/api/v1/links/1/analytics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalClicks").value(6));
    }

    @Test
    void groupsClicksByDay() throws Exception {
        mockMvc.perform(get("/api/v1/links/1/analytics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.clicksByDay", hasSize(3)))
                .andExpect(jsonPath("$.data.clicksByDay[0].date").value("2026-02-08"))
                .andExpect(jsonPath("$.data.clicksByDay[0].count").value(3))
                .andExpect(jsonPath("$.data.clicksByDay[1].date").value("2026-02-09"))
                .andExpect(jsonPath("$.data.clicksByDay[1].count").value(2))
                .andExpect(jsonPath("$.data.clicksByDay[2].date").value("2026-02-10"))
                .andExpect(jsonPath("$.data.clicksByDay[2].count").value(1));
    }

    @Test
    void returnsRecentClicksWithCorrectFields() throws Exception {
        mockMvc.perform(get("/api/v1/links/1/analytics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.recentClicks", hasSize(6)))
                .andExpect(jsonPath("$.data.recentClicks[0].id").isNumber())
                .andExpect(jsonPath("$.data.recentClicks[0].clicked_at").isNotEmpty())
                .andExpect(jsonPath("$.data.recentClicks[0].user_agent").isNotEmpty());
    }

    @Test
    void returns404ForNonExistentLink() throws Exception {
        mockMvc.perform(get("/api/v1/links/999/analytics"))
                .andExpect(status().isNotFound());
    }
}
