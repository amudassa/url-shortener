package com.urlshortener.repository;

import com.urlshortener.model.Link;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public class LinkRepository {

    private final JdbcTemplate jdbc;

    private static final RowMapper<Link> LINK_ROW_MAPPER = (rs, rowNum) -> {
        Link link = new Link();
        link.setId(rs.getLong("id"));
        link.setSlug(rs.getString("slug"));
        link.setTargetUrl(rs.getString("target_url"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) link.setCreatedAt(createdAt.toLocalDateTime());
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) link.setUpdatedAt(updatedAt.toLocalDateTime());
        return link;
    };

    private static final RowMapper<Link> LINK_WITH_CLICKS_MAPPER = (rs, rowNum) -> {
        Link link = new Link();
        link.setId(rs.getLong("id"));
        link.setSlug(rs.getString("slug"));
        link.setTargetUrl(rs.getString("target_url"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) link.setCreatedAt(createdAt.toLocalDateTime());
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) link.setUpdatedAt(updatedAt.toLocalDateTime());
        link.setTotalClicks(rs.getInt("total_clicks"));
        return link;
    };

    public LinkRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Link> findAll() {
        return jdbc.query(
            "SELECT l.*, COALESCE(c.cnt, 0) AS total_clicks " +
            "FROM links l " +
            "LEFT JOIN (SELECT link_id, COUNT(*) AS cnt FROM clicks GROUP BY link_id) c " +
            "ON c.link_id = l.id " +
            "ORDER BY l.created_at DESC",
            LINK_WITH_CLICKS_MAPPER
        );
    }

    public Optional<Link> findById(Long id) {
        List<Link> results = jdbc.query(
            "SELECT l.*, COALESCE(c.cnt, 0) AS total_clicks " +
            "FROM links l " +
            "LEFT JOIN (SELECT link_id, COUNT(*) AS cnt FROM clicks WHERE link_id = ? GROUP BY link_id) c " +
            "ON c.link_id = l.id " +
            "WHERE l.id = ?",
            LINK_WITH_CLICKS_MAPPER, id, id
        );
        return results.stream().findFirst();
    }

    public Optional<Link> findBySlug(String slug) {
        List<Link> results = jdbc.query(
            "SELECT * FROM links WHERE slug = ?",
            LINK_ROW_MAPPER, slug
        );
        return results.stream().findFirst();
    }

    public Link save(String slug, String targetUrl) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO links (slug, target_url) VALUES (?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, slug);
            ps.setString(2, targetUrl);
            return ps;
        }, keyHolder);

        Long id = ((Number) keyHolder.getKeys().get("id")).longValue();
        return findById(id).orElseThrow();
    }

    public Link update(Long id, String slug, String targetUrl) {
        int rows = jdbc.update(
            "UPDATE links SET slug = ?, target_url = ?, updated_at = NOW() WHERE id = ?",
            slug, targetUrl, id
        );
        if (rows == 0) return null;
        return findById(id).orElse(null);
    }

    public boolean deleteById(Long id) {
        int rows = jdbc.update("DELETE FROM links WHERE id = ?", id);
        return rows > 0;
    }
}
