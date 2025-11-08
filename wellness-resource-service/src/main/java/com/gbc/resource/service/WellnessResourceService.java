package com.gbc.resource.service;

import com.gbc.resource.model.WellnessResource;
import com.gbc.resource.repository.WellnessResourceRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WellnessResourceService {

    private final WellnessResourceRepository repo;

    public WellnessResourceService(WellnessResourceRepository repo) {
        this.repo = repo;
    }

    // -------------------------------------------------------
    // GET ALL RESOURCES (cached)
    // -------------------------------------------------------
    @Cacheable(value = "resources")
    public List<WellnessResource> getAll() {
        return repo.findAll();
    }

    // -------------------------------------------------------
    // GET BY ID (cached)
    // -------------------------------------------------------
    @Cacheable(value = "resource", key = "#id")
    public WellnessResource getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // -------------------------------------------------------
    // CREATE (PUT into cache + evict lists)
    // -------------------------------------------------------
    @Caching(
            put = {
                    @CachePut(value = "resource", key = "#result.id")
            },
            evict = {
                    @CacheEvict(value = "resources", allEntries = true),
                    @CacheEvict(value = "resourcesByCategory", allEntries = true),
                    @CacheEvict(value = "resourcesSearch", allEntries = true)
            }
    )
    public WellnessResource create(WellnessResource resource) {
        return repo.save(resource);
    }

    // -------------------------------------------------------
    // UPDATE (same caching logic as create)
    // -------------------------------------------------------
    @Caching(
            put = {
                    @CachePut(value = "resource", key = "#id")
            },
            evict = {
                    @CacheEvict(value = "resources", allEntries = true),
                    @CacheEvict(value = "resourcesByCategory", allEntries = true),
                    @CacheEvict(value = "resourcesSearch", allEntries = true)
            }
    )
    public WellnessResource update(Long id, WellnessResource resource) {
        WellnessResource existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTitle(resource.getTitle());
        existing.setDescription(resource.getDescription());
        existing.setCategory(resource.getCategory());
        existing.setUrl(resource.getUrl());

        return repo.save(existing);
    }

    // -------------------------------------------------------
    // DELETE (evict all related caches)
    // -------------------------------------------------------
    @Caching(evict = {
            @CacheEvict(value = "resource", key = "#id"),
            @CacheEvict(value = "resources", allEntries = true),
            @CacheEvict(value = "resourcesByCategory", allEntries = true),
            @CacheEvict(value = "resourcesSearch", allEntries = true)
    })
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // -------------------------------------------------------
    // CLEAR ALL CACHES
    // -------------------------------------------------------
    @Caching(evict = {
            @CacheEvict(value = "resource", allEntries = true),
            @CacheEvict(value = "resources", allEntries = true),
            @CacheEvict(value = "resourcesByCategory", allEntries = true),
            @CacheEvict(value = "resourcesSearch", allEntries = true)
    })
    public void clearCache() {
        // No logic needed
    }

    // -------------------------------------------------------
    // CATEGORY FILTER (cached by category)
    // -------------------------------------------------------
    @Cacheable(value = "resourcesByCategory", key = "#category")
    public List<WellnessResource> getByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    // -------------------------------------------------------
    // SEARCH (cached by keyword)
    // -------------------------------------------------------
    @Cacheable(value = "resourcesSearch", key = "#keyword")
    public List<WellnessResource> search(String keyword) {
        return repo.searchByKeyword(keyword.toLowerCase());
    }
}
