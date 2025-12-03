package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Venue;
import java.util.List;

public interface GetVenueUseCase {
    Venue getVenueById(Long id);

    List<Venue> getAllVenues();
}
