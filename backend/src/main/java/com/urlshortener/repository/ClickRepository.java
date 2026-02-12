package com.urlshortener.repository;

import com.urlshortener.dto.ClicksByDayDto;
import com.urlshortener.dto.ClickEventDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class ClickRepository {

    private final JdbcTemplate jdbc;

    public ClickRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Long linkId, String userAgent) {
        jdbc.update("INSERT INTO clicks (link_id, user_agent) VALUES (?, ?)", linkId, userAgent);
    }

    public int countByLinkId(Long linkId) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM clicks WHERE link_id = ?",
            Integer.class, linkId
        );
        return count != null ? count : 0;
    }

    public List<ClicksByDayDto> findClicksByDay(Long linkId) {
        return jdbc.query(
            "SELECT CAST(clicked_at AS DATE) AS date, COUNT(*) AS count " +
            "FROM clicks WHERE link_id = ? " +
            "GROUP BY CAST(clicked_at AS DATE) " +
            "ORDER BY date ASC",
            (rs, rowNum) -> new ClicksByDayDto(rs.getString("date"), rs.getInt("count")),
            linkId
        );
    }

    public List<ClickEventDto> findRecentByLinkId(Long linkId, int limit) {
        return jdbc.query(
            "SELECT id, clicked_at, user_agent FROM clicks " +
            "WHERE link_id = ? ORDER BY clicked_at DESC LIMIT ?",
            (rs, rowNum) -> {
                Timestamp ts = rs.getTimestamp("clicked_at");
                return new ClickEventDto(
                    rs.getLong("id"),
                    ts != null ? ts.toInstant().toString() : null,
                    rs.getString("user_agent")
                );
            },
            linkId, limit
        );
    }
}
