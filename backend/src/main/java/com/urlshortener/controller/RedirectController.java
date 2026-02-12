package com.urlshortener.controller;

import com.urlshortener.exception.AppException;
import com.urlshortener.model.Link;
import com.urlshortener.service.AnalyticsService;
import com.urlshortener.service.LinkService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class RedirectController {

    private final LinkService linkService;
    private final AnalyticsService analyticsService;

    public RedirectController(LinkService linkService, AnalyticsService analyticsService) {
        this.linkService = linkService;
        this.analyticsService = analyticsService;
    }

    @GetMapping("/{slug}")
    public ResponseEntity<Void> redirect(
            @PathVariable String slug,
            @RequestHeader(value = HttpHeaders.USER_AGENT, required = false) String userAgent) {
        Link link = linkService.getLinkBySlug(slug)
                .orElseThrow(() -> new AppException("NOT_FOUND", "No link found for slug: " + slug, 404));

        analyticsService.recordClick(link.getId(), userAgent);

        return ResponseEntity.status(302)
                .location(URI.create(link.getTargetUrl()))
                .build();
    }
}
