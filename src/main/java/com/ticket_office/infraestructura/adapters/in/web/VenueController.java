package com.ticket_office.infraestructura.adapters.in.web;

import com.ticket_office.dominio.model.Venue;
import com.ticket_office.dominio.ports.in.*;
import com.ticket_office.infraestructura.adapters.in.web.dto.VenueRequestDTO;
import com.ticket_office.infraestructura.adapters.in.web.dto.VenueResponseDTO;
import com.ticket_office.infraestructura.adapters.in.web.mapper.VenueDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
@Tag(name = "Venues", description = "API for venue management (event locations)")
public class VenueController {

    private final CreateVenueUseCase createVenueUseCase;
    private final GetVenueUseCase getVenueUseCase;
    private final UpdateVenueUseCase updateVenueUseCase;
    private final DeleteVenueUseCase deleteVenueUseCase;
    private final VenueDtoMapper venueDtoMapper;

    @Operation(summary = "Create a new venue", description = "Create a new venue with the provided info.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Venue created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = VenueResponseDTO.class)))
    })
    @PostMapping
    public ResponseEntity<VenueResponseDTO> createVenue(@Valid @RequestBody VenueRequestDTO requestDTO) {
        CreateVenueCommand command = CreateVenueCommand.builder()
                .name(requestDTO.getName())
                .country(requestDTO.getCountry())
                .address(requestDTO.getAddress())
                .city(requestDTO.getCity())
                .state(requestDTO.getState())
                .zipCode(requestDTO.getZipCode())
                .build();

        Venue venue = createVenueUseCase.createVenue(command);
        return new ResponseEntity<>(venueDtoMapper.toResponse(venue), HttpStatus.CREATED);
    }

    @Operation(summary = "Get a venue with its ID", description = "Return an specific venue due to its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Venue found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = VenueResponseDTO.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<VenueResponseDTO> getVenueById(@PathVariable Long id) {
        Venue venue = getVenueUseCase.getVenueById(id);
        return ResponseEntity.ok(venueDtoMapper.toResponse(venue));
    }

    @Operation(summary = "List all venues", description = "Return a list with all registered venues")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Venues list obtained successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = VenueResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<VenueResponseDTO>> getAllVenues() {
        List<VenueResponseDTO> response = getVenueUseCase.getAllVenues().stream()
                .map(venueDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update a venue", description = "Update an existing venue's information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Venue updated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = VenueResponseDTO.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<VenueResponseDTO> updateVenue(
            @PathVariable Long id,
            @Valid @RequestBody VenueRequestDTO requestDTO) {

        UpdateVenueCommand command = UpdateVenueCommand.builder()
                .id(id)
                .name(requestDTO.getName())
                .country(requestDTO.getCountry())
                .address(requestDTO.getAddress())
                .city(requestDTO.getCity())
                .state(requestDTO.getState())
                .zipCode(requestDTO.getZipCode())
                .build();

        Venue venue = updateVenueUseCase.updateVenue(command);
        return ResponseEntity.ok(venueDtoMapper.toResponse(venue));
    }

    @Operation(summary = "Delete a venue", description = "Delete a venue due to its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Venue deleted successfully")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
        deleteVenueUseCase.deleteVenue(id);
        return ResponseEntity.noContent().build();
    }
}