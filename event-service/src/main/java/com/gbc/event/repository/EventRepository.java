package com.gbc.event.repository;

import com.gbc.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByDateBetween(LocalDateTime start, LocalDateTime end);
    List<Event> findByLocationContainingIgnoreCase(String location);
}
