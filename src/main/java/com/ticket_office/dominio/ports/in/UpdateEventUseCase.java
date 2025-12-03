package com.ticket_office.dominio.ports.in;

import com.ticket_office.dominio.model.Event;

public interface UpdateEventUseCase {
    Event updateEvent(UpdateEventCommand command);
}
