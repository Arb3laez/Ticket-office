package com.ticket_office.aplicacion.usecase;

import com.ticket_office.dominio.ports.in.DeleteVenueUseCase;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteVenueUseCaseImpl implements DeleteVenueUseCase {

    private final VenueRepositoryPort venueRepository;

    @Override
    public void deleteVenue(Long id) {
        if (!venueRepository.existsById(id)) {
            throw new RuntimeException("Venue not found with ID: " + id);
        }
        venueRepository.deleteById(id);
    }
}
