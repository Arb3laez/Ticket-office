package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.UpdateVenueCommand;
import com.ticket_office.dominio.ports.in.UpdateVenueUseCase;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdateVenueUseCaseImpl implements UpdateVenueUseCase {

    private final VenueRepositoryPort venueRepository;

    @Override
    public Venue updateVenue(UpdateVenueCommand command) {
        Long id = command.getId();
        if (!venueRepository.existsById(id)) {
            throw new RuntimeException("Venue not found with ID: " + id);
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

        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found with ID: " + id));

        venue.setName(command.getName());
        venue.setCountry(command.getCountry());
        venue.setAddress(command.getAddress());
        venue.setCity(command.getCity());
        venue.setState(command.getState());
        venue.setZipCode(command.getZipCode());

        return venueRepository.save(venue);
    }
}
