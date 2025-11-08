package com.gbc.resource.repository;

import com.gbc.resource.model.WellnessResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WellnessResourceRepository extends JpaRepository<WellnessResource, Long> {

    // Filter by category (case-insensitive)
    List<WellnessResource> findByCategoryIgnoreCase(String category);

    // Keyword search (title + description)
    @Query("SELECT r FROM WellnessResource r " +
            "WHERE LOWER(r.title) LIKE %:keyword% " +
            "OR LOWER(r.description) LIKE %:keyword%")
    List<WellnessResource> searchByKeyword(String keyword);
}
