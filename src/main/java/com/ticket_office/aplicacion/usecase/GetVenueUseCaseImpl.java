package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.GetVenueUseCase;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetVenueUseCaseImpl implements GetVenueUseCase {

    private final VenueRepositoryPort venueRepository;

    @Override
    public Venue getVenueById(Long id) {
        if (!venueRepository.existsById(id)) {
            throw new RuntimeException("Venue not found with ID: " + id);
        }
        return venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found with ID: " + id));
    }

    @Override
    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }
}
