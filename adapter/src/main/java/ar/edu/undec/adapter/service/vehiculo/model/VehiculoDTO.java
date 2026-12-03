package ar.edu.undec.adapter.service.vehiculo.model;

import vehiculo.modelo.TipoVehiculo;

import java.time.LocalDate;
import java.util.UUID;

public record VehiculoDTO(
        UUID id,
        String patente,
        String marca,
        LocalDate fechaIngreso,
        TipoVehiculo tipo,
        double tarifaDiaria
) {
}
