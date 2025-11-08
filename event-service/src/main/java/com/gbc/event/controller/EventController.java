package com.gbc.event.controller;

import com.gbc.event.model.Event;
import com.gbc.event.service.EventService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;
    public EventController(EventService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Event>> all() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> one(@PathVariable Long id) {
        Event e = service.findById(id);
        return e != null ? ResponseEntity.ok(e) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Event> create(@Valid @RequestBody Event e) {
        return ResponseEntity.ok(service.create(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> update(@PathVariable Long id, @Valid @RequestBody Event e) {
        Event updated = service.update(id, e);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Register / Unregister
    @PostMapping("/{id}/register")
    public ResponseEntity<Event> register(@PathVariable Long id) {
        Event e = service.register(id);
        return e != null ? ResponseEntity.ok(e) : ResponseEntity.badRequest().build();
    }

    @PostMapping("/{id}/unregister")
    public ResponseEntity<Event> unregister(@PathVariable Long id) {
        Event e = service.unregister(id);
        return e != null ? ResponseEntity.ok(e) : ResponseEntity.badRequest().build();
    }

    // Filters
    @GetMapping("/by-date")
    public ResponseEntity<List<Event>> byDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(service.findByDateRange(start, end));
    }

    @GetMapping("/by-location")
    public ResponseEntity<List<Event>> byLocation(@RequestParam String q) {
        return ResponseEntity.ok(service.findByLocation(q));
    }
}
