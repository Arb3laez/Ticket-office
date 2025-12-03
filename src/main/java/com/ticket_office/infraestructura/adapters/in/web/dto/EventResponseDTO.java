package com.ticket_office.infraestructura.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Complete event information with its associated Colombian venue", name = "EventResponse")
public class EventResponseDTO {

    @Schema(description = "Event's ID", example = "1")
    private Long id;

    @Schema(description = "Event's title", example = "Vives Tour 2025 - Barranquilla")
    private String title;

    @Schema(description = "Detailed description of the event", example = "Carlos Vives concert featuring traditional Colombian music and pop fusion")
    private String description;

    @Schema(description = "Venue information where the event takes place")
    private VenueResponseDTO venue;

    @Schema(description = "Event date (format: YYYY-MM-DD)", example = "2025-12-15")
    private String date;

    @Schema(description = "Event start time", example = "20:00:00")
    private LocalTime hour;

    @Schema(description = "Ticket base price (in COP)", example = "250000.00")
    private Double price;

    @Schema(description = "Event organizer or promoter", example = "Ocesa Colombia")
    private String hostedBy;
}
