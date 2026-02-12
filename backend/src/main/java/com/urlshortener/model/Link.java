package com.urlshortener.model;

import java.time.LocalDateTime;

public class Link {
    private Long id;
    private String slug;
    private String targetUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int totalClicks;

    public Link() {}

    public Link(Long id, String slug, String targetUrl, LocalDateTime createdAt, LocalDateTime updatedAt, int totalClicks) {
        this.id = id;
        this.slug = slug;
        this.targetUrl = targetUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.totalClicks = totalClicks;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getTargetUrl() { return targetUrl; }
    public void setTargetUrl(String targetUrl) { this.targetUrl = targetUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public int getTotalClicks() { return totalClicks; }
    public void setTotalClicks(int totalClicks) { this.totalClicks = totalClicks; }
}
