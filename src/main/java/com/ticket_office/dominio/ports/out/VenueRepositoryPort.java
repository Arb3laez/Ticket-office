package com.ticket_office.dominio.ports.out;

import com.ticket_office.dominio.model.Venue;
import java.util.List;
import java.util.Optional;

public interface VenueRepositoryPort {
    Venue save(Venue venue);

    Optional<Venue> findById(Long id);

    List<Venue> findAll();

    boolean existsByName(String name);

    boolean existsById(Long id);

    void deleteById(Long id);
}
