package com.ticket_office.infraestructura.adapters.in.web.mapper;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.infraestructura.adapters.in.web.dto.VenueResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenueDtoMapper {
    VenueResponseDTO toResponse(Venue venue);
}
