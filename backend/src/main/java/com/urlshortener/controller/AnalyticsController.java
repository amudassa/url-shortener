package com.urlshortener.controller;

import com.urlshortener.dto.AnalyticsResponse;
import com.urlshortener.dto.ApiResponse;
import com.urlshortener.dto.ClicksByDayDto;
import com.urlshortener.dto.ClickEventDto;
import com.urlshortener.exception.AppException;
import com.urlshortener.service.AnalyticsService;
import com.urlshortener.service.LinkService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/links")
public class AnalyticsController {

    private final LinkService linkService;
    private final AnalyticsService analyticsService;

    public AnalyticsController(LinkService linkService, AnalyticsService analyticsService) {
        this.linkService = linkService;
        this.analyticsService = analyticsService;
    }

    @GetMapping("/{id}/analytics")
    public ResponseEntity<ApiResponse<AnalyticsResponse>> getAnalytics(@PathVariable Long id) {
        linkService.getLinkById(id)
                .orElseThrow(() -> new AppException("NOT_FOUND", "Link not found", 404));

        int totalClicks = analyticsService.getTotalClicks(id);
        List<ClicksByDayDto> clicksByDay = analyticsService.getClicksByDay(id);
        List<ClickEventDto> recentClicks = analyticsService.getRecentClicks(id, 50);

        return ResponseEntity.ok(ApiResponse.success(
                new AnalyticsResponse(totalClicks, clicksByDay, recentClicks)));
    }
}
