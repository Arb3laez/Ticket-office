package com.ticket_office.infraestructura.adapters.out.jpa.mapper;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.infraestructura.adapters.out.jpa.entity.EventEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { VenueDboMapper.class })
public interface EventDboMapper {

    // De entity JPA a dominio (sí mapeamos venue)
    @Mapping(target = "venue", source = "venue")
    Event toDomain(EventEntity entity);

    // De dominio a entity JPA (NO mapeamos venue)
    @Mapping(target = "venue", ignore = true)
    EventEntity toEntity(Event domain);
}
