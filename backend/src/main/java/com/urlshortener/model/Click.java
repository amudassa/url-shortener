package com.urlshortener.model;

import java.time.LocalDateTime;

public class Click {
    private Long id;
    private Long linkId;
    private LocalDateTime clickedAt;
    private String userAgent;

    public Click() {}

    public Click(Long id, Long linkId, LocalDateTime clickedAt, String userAgent) {
        this.id = id;
        this.linkId = linkId;
        this.clickedAt = clickedAt;
        this.userAgent = userAgent;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getLinkId() { return linkId; }
    public void setLinkId(Long linkId) { this.linkId = linkId; }
    public LocalDateTime getClickedAt() { return clickedAt; }
    public void setClickedAt(LocalDateTime clickedAt) { this.clickedAt = clickedAt; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
}
