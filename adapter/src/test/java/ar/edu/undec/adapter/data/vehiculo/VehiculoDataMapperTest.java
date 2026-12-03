package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.junit.jupiter.api.Test;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VehiculoDataMapperTest {

    private final VehiculoDataMapper mapper = new VehiculoDataMapper();

    @Test
    void toEntity_conVehiculoDeDominio_mapeaTodosLosCampos() {
        UUID id = UUID.randomUUID();
        Vehiculo vehiculo = Vehiculo.reconstruir(
                id,
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );

        VehiculoEntity entity = mapper.toEntity(vehiculo);

        assertAll(
                () -> assertEquals(id, entity.getId()),
                () -> assertEquals("AB123CD", entity.getPatente()),
                () -> assertEquals("Toyota", entity.getMarca()),
                () -> assertEquals(LocalDate.of(2025, 5, 10), entity.getFechaIngreso()),
                () -> assertEquals(TipoVehiculo.CAMIONETA, entity.getTipo()),
                () -> assertEquals(60000, entity.getTarifaDiaria())
        );
    }

    @Test
    void toDomain_conEntidadPersistida_reconstruyeVehiculoConMismaIdentidadYDatos() {
        UUID id = UUID.randomUUID();
        VehiculoEntity entity = new VehiculoEntity(
                id,
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );

        Vehiculo vehiculo = mapper.toDomain(entity);

        assertAll(
                () -> assertEquals(id, vehiculo.getId()),
                () -> assertEquals("AB123CD", vehiculo.getPatente()),
                () -> assertEquals("Toyota", vehiculo.getMarca()),
                () -> assertEquals(LocalDate.of(2025, 5, 10), vehiculo.getFechaIngreso()),
                () -> assertEquals(TipoVehiculo.CAMIONETA, vehiculo.getTipo()),
                () -> assertEquals(60000, vehiculo.getTarifaDiaria())
        );
    }
}
