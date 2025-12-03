package com.ticket_office.infraestructura.adapters.out.jpa;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.out.VenueRepositoryPort;
import com.ticket_office.infraestructura.adapters.out.jpa.entity.VenueEntity;
import com.ticket_office.infraestructura.adapters.out.jpa.mapper.VenueDboMapper;
import com.ticket_office.infraestructura.adapters.out.jpa.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class VenueJpaAdapter implements VenueRepositoryPort {

    private final VenueRepository venueRepository;
    private final VenueDboMapper venueMapper;

    @Override
    public Venue save(Venue venue) {
        VenueEntity entity = venueMapper.toEntity(venue);
        VenueEntity savedEntity = venueRepository.save(entity);
        return venueMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Venue> findById(Long id) {
        return venueRepository.findById(id)
                .map(venueMapper::toDomain);
    }

    @Override
    public List<Venue> findAll() {
        return venueRepository.findAll().stream()
                .map(venueMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByName(String name) {
        return venueRepository.existsByName(name);
    }

    @Override
    public boolean existsById(Long id) {
        return venueRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        venueRepository.deleteById(id);
    }
}
