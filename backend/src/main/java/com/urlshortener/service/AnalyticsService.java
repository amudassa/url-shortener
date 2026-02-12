package com.urlshortener.service;

import com.urlshortener.dto.ClicksByDayDto;
import com.urlshortener.dto.ClickEventDto;
import com.urlshortener.repository.ClickRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnalyticsService {

    private final ClickRepository clickRepo;

    public AnalyticsService(ClickRepository clickRepo) {
        this.clickRepo = clickRepo;
    }

    @Transactional
    public void recordClick(Long linkId, String userAgent) {
        clickRepo.save(linkId, userAgent);
    }

    public int getTotalClicks(Long linkId) {
        return clickRepo.countByLinkId(linkId);
    }

    public List<ClicksByDayDto> getClicksByDay(Long linkId) {
        return clickRepo.findClicksByDay(linkId);
    }

    public List<ClickEventDto> getRecentClicks(Long linkId, int limit) {
        return clickRepo.findRecentByLinkId(linkId, limit);
    }
}
