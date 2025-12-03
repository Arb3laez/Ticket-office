package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Event;
import java.util.List;

public interface GetEventUseCase {
    Event getEventById(Long id);
    List<Event> getAllEvents();
    List<Event> getEventsByVenueId(Long venueId);
}
