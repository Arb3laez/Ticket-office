package com.ticket_office.dominio.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    private Long id;
    private String title;
    private String description;
    private Venue venue;
    private String date;
    private LocalTime hour;
    private Double price;
    private String hostedBy;
}
