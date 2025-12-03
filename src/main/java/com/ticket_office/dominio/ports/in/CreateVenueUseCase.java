package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Venue;

public interface CreateVenueUseCase {
    Venue createVenue(CreateVenueCommand command);
}
