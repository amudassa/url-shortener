package com.urlshortener.controller;

import com.urlshortener.dto.ApiResponse;
import com.urlshortener.dto.CreateLinkRequest;
import com.urlshortener.dto.LinkResponse;
import com.urlshortener.exception.AppException;
import com.urlshortener.model.Link;
import com.urlshortener.service.LinkService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/links")
public class LinkController {

    private final LinkService linkService;

    @Value("${app.base-url}")
    private String baseUrl;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LinkResponse>> create(@RequestBody CreateLinkRequest req) {
        if (req.getTargetUrl() == null || req.getTargetUrl().isBlank()) {
            throw new AppException("MISSING_FIELD", "targetUrl is required");
        }
        Link link = linkService.createLink(req.getTargetUrl(), req.getSlug());
        return ResponseEntity.status(201).body(ApiResponse.success(new LinkResponse(link, baseUrl)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LinkResponse>>> list() {
        List<LinkResponse> links = linkService.getAllLinks().stream()
                .map(l -> new LinkResponse(l, baseUrl))
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(links));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LinkResponse>> getById(@PathVariable Long id) {
        Link link = linkService.getLinkById(id)
                .orElseThrow(() -> new AppException("NOT_FOUND", "Link not found", 404));
        return ResponseEntity.ok(ApiResponse.success(new LinkResponse(link, baseUrl)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LinkResponse>> update(@PathVariable Long id, @RequestBody CreateLinkRequest req) {
        if (req.getTargetUrl() == null || req.getTargetUrl().isBlank()) {
            throw new AppException("MISSING_FIELD", "targetUrl is required");
        }
        Link link = linkService.updateLink(id, req.getTargetUrl(), req.getSlug());
        return ResponseEntity.ok(ApiResponse.success(new LinkResponse(link, baseUrl)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = linkService.deleteLink(id);
        if (!deleted) {
            throw new AppException("NOT_FOUND", "Link not found", 404);
        }
        return ResponseEntity.noContent().build();
    }
}
