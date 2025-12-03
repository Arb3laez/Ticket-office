package com.ticket_office.infraestructura.config;

import com.ticket_office.aplicacion.usecase.*;
import com.ticket_office.dominio.ports.in.*;
import com.ticket_office.dominio.ports.out.EventRepositoryPort;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateEventUseCase createEventUseCase(EventRepositoryPort eventRepository,
            VenueRepositoryPort venueRepository) {
        return new CreateEventUseCaseImpl(eventRepository, venueRepository);
    }

    @Bean
    public GetEventUseCase getEventUseCase(EventRepositoryPort eventRepository) {
        return new GetEventUseCaseImpl(eventRepository);
    }

    @Bean
    public UpdateEventUseCase updateEventUseCase(EventRepositoryPort eventRepository,
            VenueRepositoryPort venueRepository) {
        return new UpdateEventUseCaseImpl(eventRepository, venueRepository);
    }

    @Bean
    public DeleteEventUseCase deleteEventUseCase(EventRepositoryPort eventRepository) {
        return new DeleteEventUseCaseImpl(eventRepository);
    }

    @Bean
    public CreateVenueUseCase createVenueUseCase(VenueRepositoryPort venueRepository) {
        return new CreateVenueUseCaseImpl(venueRepository);
    }

    @Bean
    public GetVenueUseCase getVenueUseCase(VenueRepositoryPort venueRepository) {
        return new GetVenueUseCaseImpl(venueRepository);
    }

    @Bean
    public UpdateVenueUseCase updateVenueUseCase(VenueRepositoryPort venueRepository) {
        return new UpdateVenueUseCaseImpl(venueRepository);
    }

    @Bean
    public DeleteVenueUseCase deleteVenueUseCase(VenueRepositoryPort venueRepository) {
        return new DeleteVenueUseCaseImpl(venueRepository);
    }
}
