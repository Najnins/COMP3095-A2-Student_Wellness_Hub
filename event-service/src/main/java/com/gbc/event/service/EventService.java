package com.gbc.event.service;

import com.gbc.event.model.Event;
import com.gbc.event.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {
    private final EventRepository repo;

    public EventService(EventRepository repo) { this.repo = repo; }

    public List<Event> findAll() { return repo.findAll(); }

    public Event findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public Event create(Event e) {
        e.setId(null);
        if (e.getRegisteredStudents() == null) e.setRegisteredStudents(0);
        return repo.save(e);
    }

    @Transactional
    public Event update(Long id, Event incoming) {
        Event existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTitle(incoming.getTitle());
        existing.setDescription(incoming.getDescription());
        existing.setDate(incoming.getDate());
        existing.setLocation(incoming.getLocation());
        existing.setCapacity(incoming.getCapacity());
        // keep registeredStudents as current unless explicitly changed
        if (incoming.getRegisteredStudents() != null) {
            existing.setRegisteredStudents(incoming.getRegisteredStudents());
        }
        return repo.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Event> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return repo.findByDateBetween(start, end);
    }

    public List<Event> findByLocation(String q) {
        return repo.findByLocationContainingIgnoreCase(q);
    }

    @Transactional
    public Event register(Long id) {
        Event e = repo.findById(id).orElse(null);
        if (e == null) return null;
        if (e.getRegisteredStudents() >= e.getCapacity()) return null; // full
        e.setRegisteredStudents(e.getRegisteredStudents() + 1);
        return repo.save(e);
    }

    @Transactional
    public Event unregister(Long id) {
        Event e = repo.findById(id).orElse(null);
        if (e == null) return null;
        if (e.getRegisteredStudents() > 0) {
            e.setRegisteredStudents(e.getRegisteredStudents() - 1);
        }
        return repo.save(e);
    }
}
