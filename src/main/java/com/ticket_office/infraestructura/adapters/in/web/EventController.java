package com.ticket_office.infraestructura.adapters.in.web;

import com.ticket_office.dominio.model.Event;
import com.ticket_office.dominio.ports.in.*;
import com.ticket_office.infraestructura.adapters.in.web.dto.EventRequestDTO;
import com.ticket_office.infraestructura.adapters.in.web.dto.EventResponseDTO;
import com.ticket_office.infraestructura.adapters.in.web.mapper.EventDtoMapper;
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
@RequestMapping("/api/events")
@RequiredArgsConstructor
@Tag(name = "Events", description = "Events Management API")
public class EventController {

    private final CreateEventUseCase createEventUseCase;
    private final GetEventUseCase getEventUseCase;
    private final UpdateEventUseCase updateEventUseCase;
    private final DeleteEventUseCase deleteEventUseCase;
    private final EventDtoMapper eventDtoMapper;

    @Operation(summary = "Create a new event", description = "Create an event with an existing associated venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Event created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventResponseDTO.class)))
    })
    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(@Valid @RequestBody EventRequestDTO requestDTO) {
        CreateEventCommand command = CreateEventCommand.builder()
                .title(requestDTO.getTitle())
                .description(requestDTO.getDescription())
                .venueId(requestDTO.getVenueId())
                .date(requestDTO.getDate())
                .hour(requestDTO.getHour())
                .price(requestDTO.getPrice())
                .hostedBy(requestDTO.getHostedBy())
                .build();

        Event event = createEventUseCase.createEvent(command);
        return new ResponseEntity<>(eventDtoMapper.toResponse(event), HttpStatus.CREATED);
    }

    @Operation(summary = "Get an event due to its ID", description = "Return an specific event with all its information including the associated venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Event found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventResponseDTO.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<EventResponseDTO> getEventById(@PathVariable Long id) {
        Event event = getEventUseCase.getEventById(id);
        return ResponseEntity.ok(eventDtoMapper.toResponse(event));
    }

    @Operation(summary = "List all events", description = "Return a list with all registered events")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Events list obtained successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<EventResponseDTO>> getAllEvents() {
        List<EventResponseDTO> response = getEventUseCase.getAllEvents().stream()
                .map(eventDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "List events due to its venue", description = "Return all the events associated to an specific venue")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Events list obtained successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventResponseDTO.class)))
    })
    @GetMapping("/venue/{venueId}")
    public ResponseEntity<List<EventResponseDTO>> getEventsByVenueId(@PathVariable Long venueId) {
        List<EventResponseDTO> response = getEventUseCase.getEventsByVenueId(venueId).stream()
                .map(eventDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an event", description = "Update an existing event's information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Event updated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EventResponseDTO.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<EventResponseDTO> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequestDTO requestDTO) {

        UpdateEventCommand command = UpdateEventCommand.builder()
                .id(id)
                .title(requestDTO.getTitle())
                .description(requestDTO.getDescription())
                .venueId(requestDTO.getVenueId())
                .date(requestDTO.getDate())
                .hour(requestDTO.getHour())
                .price(requestDTO.getPrice())
                .hostedBy(requestDTO.getHostedBy())
                .build();

        Event event = updateEventUseCase.updateEvent(command);
        return ResponseEntity.ok(eventDtoMapper.toResponse(event));
    }

    @Operation(summary = "Delete an event", description = "Delete an event due to its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Event delete successfully")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        deleteEventUseCase.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}
