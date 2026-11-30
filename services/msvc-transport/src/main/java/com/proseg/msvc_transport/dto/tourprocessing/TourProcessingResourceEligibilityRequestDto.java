package com.proseg.msvc_transport.dto.tourprocessing;

import com.proseg.msvc_transport.entity.ResourceType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TourProcessingResourceEligibilityRequestDto {

    private UUID rowId;

    private ResourceType resourceType;

    @Size(max = 200, message = "El chofer no puede superar los 200 caracteres")
    private String driver;

    @Size(max = 100, message = "El vehículo no puede superar los 100 caracteres")
    private String vehicle;

    private UUID borrowedVehicleId;

    private Integer passengers;

    private Integer tourPassengers;

    @NotNull(message = "El campo obligatorio 'Fecha Salida' está vacío")
    private LocalDate departureDate;

    @NotNull(message = "El campo obligatorio 'Hora Salida' está vacío")
    private LocalTime departureTime;

    @NotNull(message = "El campo obligatorio 'Fecha Regreso' está vacío")
    private LocalDate returnDate;

    @NotNull(message = "El campo obligatorio 'Hora Regreso' está vacío")
    private LocalTime returnTime;
}
