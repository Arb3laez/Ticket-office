package com.ticket_office.infraestructura.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Necessary data to create or update a venue in Colombia", name = "VenueRequest")
public class VenueRequestDTO {

    @Schema(
            description = "Venue's name",
            example = "Estadio Metropolitano Roberto Meléndez",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Name is required")
    @Size(max = 200, message = "Name must not exceed 200 characters")
    private String name;

    @Schema(
            description = "Country where the venue is located (in this case, always Colombia)",
            example = "Colombia",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Country is required")
    private String country;

    @Schema(
            description = "Venue's address",
            example = "Carrera 53 # 100-10",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Address is required")
    private String address;

    @Schema(
            description = "City where the venue is located",
            example = "Barranquilla",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "City is required")
    private String city;

    @Schema(
            description = "Department (state) of Colombia where the venue is located",
            example = "Atlántico"
    )
    private String state;

    @Schema(
            description = "Venue's postal code",
            example = "080001",
            requiredMode = RequiredMode.REQUIRED
    )
    @NotBlank(message = "Zip code is required")
    private String zipCode;
}
