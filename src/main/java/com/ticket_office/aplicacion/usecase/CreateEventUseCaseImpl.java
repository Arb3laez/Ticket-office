package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.CreateEventCommand;
import com.ticket_office.dominio.ports.in.CreateEventUseCase;
import com.ticket_office.dominio.ports.out.EventRepositoryPort;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateEventUseCaseImpl implements CreateEventUseCase {

    private final EventRepositoryPort eventRepository;
    private final VenueRepositoryPort venueRepository;

    @Override
    public Event createEvent(CreateEventCommand command) {
        if (eventRepository.existsByTitle(command.getTitle())) {
            throw new IllegalArgumentException("An event with title '" + command.getTitle() + "' already exists");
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

        Venue venue = venueRepository.findById(command.getVenueId())
                .orElseThrow(() -> new RuntimeException("Venue not found with ID: " + command.getVenueId()));

        Event event = Event.builder()
                .title(command.getTitle())
                .description(command.getDescription())
                .venue(venue)
                .date(command.getDate())
                .hour(command.getHour())
                .price(command.getPrice())
                .hostedBy(command.getHostedBy())
                .build();

        return eventRepository.save(event);
    }
}
