package com.urlshortener.dto;

import com.urlshortener.model.Link;

public class LinkResponse {
    private Long id;
    private String slug;
    private String targetUrl;
    private String shortUrl;
    private int totalClicks;
    private String createdAt;

    public LinkResponse(Link link, String baseUrl) {
        this.id = link.getId();
        this.slug = link.getSlug();
        this.targetUrl = link.getTargetUrl();
        this.shortUrl = baseUrl + "/" + link.getSlug();
        this.totalClicks = link.getTotalClicks();
        this.createdAt = link.getCreatedAt() != null ? link.getCreatedAt().toString() : null;
    }

    public Long getId() { return id; }
    public String getSlug() { return slug; }
    public String getTargetUrl() { return targetUrl; }
    public String getShortUrl() { return shortUrl; }
    public int getTotalClicks() { return totalClicks; }
    public String getCreatedAt() { return createdAt; }
}
