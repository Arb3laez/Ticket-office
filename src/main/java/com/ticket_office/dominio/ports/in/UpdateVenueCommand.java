package com.ticket_office.dominio.ports.in;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateVenueCommand {
    private Long id;
    private String name;
    private String country;
    private String address;
    private String city;
    private String state;
    private String zipCode;
}
