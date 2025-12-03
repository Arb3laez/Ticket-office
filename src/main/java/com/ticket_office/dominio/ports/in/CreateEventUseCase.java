package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Event;
import java.util.List;

public interface CreateEventUseCase {
    Event createEvent(CreateEventCommand command);
}
