package com.ticket_office.infraestructura.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Necessary data to create or update an event in Colombia", name = "EventRequest")
public class EventRequestDTO {

    @Schema(
            description = "Event's title",
            example = "Vives Tour 2025 - Barranquilla",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Title is required")
    private String title;

    @Schema(
            description = "Detailed description of the event",
            example = "Carlos Vives concert featuring traditional Colombian music and pop fusion",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Description is required")
    private String description;

    @Schema(
            description = "Venue ID where the event will take place",
            example = "1",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotNull(message = "Venue ID is required")
    private Long venueId;

    @Schema(
            description = "Event date (format: YYYY-MM-DD)",
            example = "2025-12-15",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Date is required")
    private String date;

    @Schema(
            description = "Event start time",
            example = "20:00:00",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotNull(message = "Hour is required")
    private LocalTime hour;

    @Schema(
            description = "Ticket base price (in COP)",
            example = "250000.00",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotNull(message = "Price is required")
    private Double price;

    @Schema(
            description = "Event organizer or promoter",
            example = "Ocesa Colombia",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Hosted by is required")
    private String hostedBy;
}
