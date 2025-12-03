package com.ticket_office.infraestructura.adapters.out.jpa.mapper;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.infraestructura.adapters.out.jpa.entity.VenueEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenueDboMapper {
    Venue toDomain(VenueEntity entity);
    VenueEntity toEntity(Venue domain);
}
