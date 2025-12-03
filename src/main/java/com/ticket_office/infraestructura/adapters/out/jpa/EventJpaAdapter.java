package com.ticket_office.infraestructura.adapters.out.jpa;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.dominio.ports.out.EventRepositoryPort;
import com.ticket_office.infraestructura.adapters.out.jpa.entity.EventEntity;
import com.ticket_office.infraestructura.adapters.out.jpa.entity.VenueEntity;
import com.ticket_office.infraestructura.adapters.out.jpa.mapper.EventDboMapper;
import com.ticket_office.infraestructura.adapters.out.jpa.repository.EventRepository;
import com.ticket_office.infraestructura.adapters.out.jpa.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EventJpaAdapter implements EventRepositoryPort {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final EventDboMapper eventMapper;

    @Override
    public Event save(Event event) {
        EventEntity entity = eventMapper.toEntity(event);

        if (event.getVenue() == null || event.getVenue().getId() == null) {
            throw new RuntimeException("Venue id is required to create an event");
        }

        Long venueId = event.getVenue().getId();

        VenueEntity venueEntity = venueRepository.findById(venueId)
                .orElseThrow(() -> new RuntimeException("Venue not found with id: " + venueId));

        entity.setVenue(venueEntity);

        EventEntity savedEntity = eventRepository.save(entity);

        return eventMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id)
                .map(eventMapper::toDomain);
    }

    @Override
    public List<Event> findAll() {
        return eventRepository.findAll().stream()
                .map(eventMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Event> findByVenueId(Long venueId) {
        return eventRepository.findByVenueId(venueId).stream()
                .map(eventMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByTitle(String title) {
        return eventRepository.existsByTitle(title);
    }

    @Override
    public boolean existsById(Long id) {
        return eventRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        eventRepository.deleteById(id);
    }
}
