package com.urlshortener.service;

import com.urlshortener.exception.AppException;
import com.urlshortener.model.Link;
import com.urlshortener.repository.LinkRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LinkService {

    private final LinkRepository linkRepo;

    public LinkService(LinkRepository linkRepo) {
        this.linkRepo = linkRepo;
    }

    public Link createLink(String targetUrl, String slug) {
        // Validate URL
        try {
            URI uri = new URI(targetUrl);
            if (uri.getScheme() == null) {
                throw new AppException("INVALID_URL", "The provided URL is not valid");
            }
        } catch (AppException e) {
            throw e;
        } catch (Exception e) {
            throw new AppException("INVALID_URL", "The provided URL is not valid");
        }

        // Generate or validate slug
        String finalSlug = (slug != null && !slug.isBlank()) ? slug : generateSlug();

        if (slug != null && !slug.isBlank() && !slug.matches("^[a-zA-Z0-9-]{3,50}$")) {
            throw new AppException("INVALID_SLUG", "Slug must be 3-50 characters, alphanumeric or hyphens");
        }

        try {
            return linkRepo.save(finalSlug, targetUrl);
        } catch (DuplicateKeyException e) {
            throw new AppException("SLUG_CONFLICT", "This slug is already in use", 409);
        }
    }

    public List<Link> getAllLinks() {
        return linkRepo.findAll();
    }

    public Optional<Link> getLinkById(Long id) {
        return linkRepo.findById(id);
    }

    public Optional<Link> getLinkBySlug(String slug) {
        return linkRepo.findBySlug(slug);
    }

    public Link updateLink(Long id, String targetUrl, String slug) {
        // Validate URL
        try {
            URI uri = new URI(targetUrl);
            if (uri.getScheme() == null) {
                throw new AppException("INVALID_URL", "The provided URL is not valid");
            }
        } catch (AppException e) {
            throw e;
        } catch (Exception e) {
            throw new AppException("INVALID_URL", "The provided URL is not valid");
        }

        // Validate slug
        if (slug != null && !slug.isBlank() && !slug.matches("^[a-zA-Z0-9-]{3,50}$")) {
            throw new AppException("INVALID_SLUG", "Slug must be 3-50 characters, alphanumeric or hyphens");
        }

        // Check link exists
        Link existing = linkRepo.findById(id)
                .orElseThrow(() -> new AppException("NOT_FOUND", "Link not found", 404));

        String finalSlug = (slug != null && !slug.isBlank()) ? slug : existing.getSlug();

        try {
            Link updated = linkRepo.update(id, finalSlug, targetUrl);
            if (updated == null) {
                throw new AppException("NOT_FOUND", "Link not found", 404);
            }
            return updated;
        } catch (DuplicateKeyException e) {
            throw new AppException("SLUG_CONFLICT", "This slug is already in use", 409);
        }
    }

    public boolean deleteLink(Long id) {
        return linkRepo.deleteById(id);
    }

    private String generateSlug() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 7);
    }
}
