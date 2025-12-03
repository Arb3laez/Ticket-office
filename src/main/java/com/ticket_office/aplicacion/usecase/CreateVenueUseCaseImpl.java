package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.CreateVenueCommand;
import com.ticket_office.dominio.ports.in.CreateVenueUseCase;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateVenueUseCaseImpl implements CreateVenueUseCase {

    private final VenueRepositoryPort venueRepository;

    @Override
    public Venue createVenue(CreateVenueCommand command) {
        if (venueRepository.existsByName(command.getName())) {
            throw new RuntimeException("Venue already exists with name: " + command.getName());
        }
        if (command.getName() == null || command.getName().isEmpty()) {
            throw new IllegalArgumentException("Venue name cannot be null or empty");
        }
        if (command.getCountry() == null || command.getCountry().isEmpty()) {
            throw new IllegalArgumentException("Venue country cannot be null or empty");
        }
        if (command.getAddress() == null || command.getAddress().isEmpty()) {
            throw new IllegalArgumentException("Venue address cannot be null or empty");
        }
        if (command.getCity() == null || command.getCity().isEmpty()) {
            throw new IllegalArgumentException("Venue city cannot be null or empty");
        }
        if (command.getState() == null || command.getState().isEmpty()) {
            throw new IllegalArgumentException("Venue state cannot be null or empty");
        }
        if (command.getZipCode() == null || command.getZipCode().isEmpty()) {
            throw new IllegalArgumentException("Venue zip code cannot be null or empty");
        }

        Venue venue = Venue.builder()
                .name(command.getName())
                .country(command.getCountry())
                .address(command.getAddress())
                .city(command.getCity())
                .state(command.getState())
                .zipCode(command.getZipCode())
                .build();

        return venueRepository.save(venue);
    }
}
