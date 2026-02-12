package com.urlshortener.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClickEventDto {
    private Long id;

    @JsonProperty("clicked_at")
    private String clickedAt;

    @JsonProperty("user_agent")
    private String userAgent;

    public ClickEventDto() {}

    public ClickEventDto(Long id, String clickedAt, String userAgent) {
        this.id = id;
        this.clickedAt = clickedAt;
        this.userAgent = userAgent;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getClickedAt() { return clickedAt; }
    public void setClickedAt(String clickedAt) { this.clickedAt = clickedAt; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
}
