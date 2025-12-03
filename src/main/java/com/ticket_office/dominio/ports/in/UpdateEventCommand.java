package com.ticket_office.dominio.ports.in;

import lombok.Builder;
import lombok.Data;
import java.time.LocalTime;

@Data
@Builder
public class UpdateEventCommand {
    private Long id;
    private String title;
    private String description;
    private Long venueId;
    private String date;
    private LocalTime hour;
    private Double price;
    private String hostedBy;
}
