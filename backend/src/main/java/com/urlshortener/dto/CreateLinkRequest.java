package com.urlshortener.dto;

public class CreateLinkRequest {
    private String targetUrl;
    private String slug;

    public String getTargetUrl() { return targetUrl; }
    public void setTargetUrl(String targetUrl) { this.targetUrl = targetUrl; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
}
