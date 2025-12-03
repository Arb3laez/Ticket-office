package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Venue;

public interface UpdateVenueUseCase {
    Venue updateVenue(UpdateVenueCommand command);
}
