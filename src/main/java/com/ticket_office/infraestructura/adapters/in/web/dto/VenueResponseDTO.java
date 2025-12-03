package com.ticket_office.infraestructura.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Venue's complete information (Colombian context)", name = "VenueResponse")
public class VenueResponseDTO {

    @Schema(description = "Venue's ID", example = "1")
    private Long id;

    @Schema(description = "Venue's name", example = "Estadio Metropolitano Roberto Meléndez")
    private String name;

    @Schema(description = "Country where the venue is located", example = "Colombia")
    private String country;

    @Schema(description = "Venue's address", example = "Carrera 53 # 100-10")
    private String address;

    @Schema(description = "City where the venue is located", example = "Barranquilla")
    private String city;

    @Schema(description = "Department (state) of Colombia where the venue is located", example = "Atlántico")
    private String state;

    @Schema(description = "Venue's postal code", example = "080001")
    private String zipCode;
}
