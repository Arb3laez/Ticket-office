package com.ticket_office.dominio.ports.out;

import com.ticket_office.dominio.model.Event;
import java.util.List;
import java.util.Optional;

public interface EventRepositoryPort {
    Event save(Event event);
    Optional<Event> findById(Long id);
    List<Event> findAll();
    List<Event> findByVenueId(Long venueId);
    boolean existsByTitle(String title);
    boolean existsById(Long id);
    void deleteById(Long id);
}
