package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.UpdateEventCommand;
import com.ticket_office.dominio.ports.in.UpdateEventUseCase;
import com.ticket_office.dominio.ports.out.EventRepositoryPort;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdateEventUseCaseImpl implements UpdateEventUseCase {

    private final EventRepositoryPort eventRepository;
    private final VenueRepositoryPort venueRepository;

    @Override
    public Event updateEvent(UpdateEventCommand command) {
        Long id = command.getId();
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid event ID");
        }
        if (command.getTitle() == null || command.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be null or empty");
        }
        if (command.getDescription() == null || command.getDescription().isEmpty()) {
            throw new IllegalArgumentException("Event description cannot be null or empty");
        }
        if (command.getDate() == null || command.getDate().isEmpty()) {
            throw new IllegalArgumentException("Event date cannot be null or empty");
        }
        if (command.getHostedBy() == null || command.getHostedBy().isEmpty()) {
            throw new IllegalArgumentException("Event must have a host");
        }

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with ID: " + id));

        Venue venue = venueRepository.findById(command.getVenueId())
                .orElseThrow(() -> new RuntimeException("Venue not found with ID: " + command.getVenueId()));

        event.setTitle(command.getTitle());
        event.setDescription(command.getDescription());
        event.setVenue(venue);
        event.setDate(command.getDate());
        event.setHour(command.getHour());
        event.setPrice(command.getPrice());
        event.setHostedBy(command.getHostedBy());

        return eventRepository.save(event);
    }
}
