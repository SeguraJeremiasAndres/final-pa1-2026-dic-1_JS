package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.junit.jupiter.api.Test;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class VehiculoServiceMapperTest {

    private final VehiculoServiceMapper mapper = new VehiculoServiceMapper();

    @Test
    void toDomain_sinIdCreaVehiculoConIdentidadGenerada() {
        VehiculoDTO dto = new VehiculoDTO(
                null,
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );

        Vehiculo vehiculo = mapper.toDomain(dto);

        assertNotNull(vehiculo.getId());
        assertEquals(dto.patente(), vehiculo.getPatente());
        assertEquals(dto.marca(), vehiculo.getMarca());
    }

    @Test
    void toDto_conVehiculoDeDominio_mapeaTodosLosCampos() {
        UUID id = UUID.randomUUID();
        Vehiculo vehiculo = Vehiculo.reconstruir(
                id,
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );

        VehiculoDTO dto = mapper.toDto(vehiculo);

        assertAll(
                () -> assertEquals(id, dto.id()),
                () -> assertEquals(vehiculo.getPatente(), dto.patente()),
                () -> assertEquals(vehiculo.getMarca(), dto.marca()),
                () -> assertEquals(vehiculo.getFechaIngreso(), dto.fechaIngreso()),
                () -> assertEquals(vehiculo.getTipo(), dto.tipo()),
                () -> assertEquals(vehiculo.getTarifaDiaria(), dto.tarifaDiaria())
        );
    }
}
