package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.dominio.ports.in.GetEventUseCase;
import com.ticket_office.dominio.ports.out.EventRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetEventUseCaseImpl implements GetEventUseCase {

    private final EventRepositoryPort eventRepository;

    @Override
    public Event getEventById(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid event ID");
        }
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with ID: " + id));
    }

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public List<Event> getEventsByVenueId(Long venueId) {
        if (venueId <= 0) {
            throw new IllegalArgumentException("Invalid venue ID");
        }
        return eventRepository.findByVenueId(venueId);
    }
}
