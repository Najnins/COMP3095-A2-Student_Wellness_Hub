package com.gbc.resource.controller;

import com.gbc.resource.model.WellnessResource;
import com.gbc.resource.service.WellnessResourceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class WellnessResourceController {

    private final WellnessResourceService service;

    public WellnessResourceController(WellnessResourceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<WellnessResource>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WellnessResource> get(@PathVariable Long id) {
        WellnessResource r = service.getById(id);
        return (r != null) ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<WellnessResource>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }

    @GetMapping("/search")
    public ResponseEntity<List<WellnessResource>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(service.search(q));
    }

    @PostMapping
    public ResponseEntity<WellnessResource> create(@Valid @RequestBody WellnessResource r) {
        return ResponseEntity.ok(service.create(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WellnessResource> update(@PathVariable Long id, @Valid @RequestBody WellnessResource r) {
        return ResponseEntity.ok(service.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/cache/clear")
    public ResponseEntity<String> clearCache() {
        service.clearCache();
        return ResponseEntity.ok("Caches cleared.");
    }
}
