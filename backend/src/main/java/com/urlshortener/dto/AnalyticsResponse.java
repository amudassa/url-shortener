package com.urlshortener.dto;

import java.util.List;

public class AnalyticsResponse {
    private int totalClicks;
    private List<ClicksByDayDto> clicksByDay;
    private List<ClickEventDto> recentClicks;

    public AnalyticsResponse(int totalClicks, List<ClicksByDayDto> clicksByDay, List<ClickEventDto> recentClicks) {
        this.totalClicks = totalClicks;
        this.clicksByDay = clicksByDay;
        this.recentClicks = recentClicks;
    }

    public int getTotalClicks() { return totalClicks; }
    public List<ClicksByDayDto> getClicksByDay() { return clicksByDay; }
    public List<ClickEventDto> getRecentClicks() { return recentClicks; }
}
