package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.BuscarVehiculoPorPatenteImpl;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.RegistrarVehiculoImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Import({
        VehiculoDataMapper.class,
        RegistrarVehiculoImpl.class,
        BuscarVehiculoPorPatenteImpl.class
})
class VehiculoPersistenciaIntegracionTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private RegistrarVehiculoImpl registrarVehiculo;

    @Autowired
    private BuscarVehiculoPorPatenteImpl buscarVehiculoPorPatente;

    @Test
    void guardarYBuscarPorPatente_persisteYRecuperaElVehiculoCompleto() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.now().minusDays(1),
                TipoVehiculo.CAMIONETA,
                60000
        );

        registrarVehiculo.guardar(vehiculo);
        entityManager.flush();
        entityManager.clear();

        Vehiculo recuperado = buscarVehiculoPorPatente.buscarPorPatente("AB123CD").orElseThrow();

        assertAll(
                () -> assertEquals(vehiculo.getId(), recuperado.getId()),
                () -> assertEquals(vehiculo.getPatente(), recuperado.getPatente()),
                () -> assertEquals(vehiculo.getMarca(), recuperado.getMarca()),
                () -> assertEquals(vehiculo.getFechaIngreso(), recuperado.getFechaIngreso()),
                () -> assertEquals(vehiculo.getTipo(), recuperado.getTipo()),
                () -> assertEquals(vehiculo.getTarifaDiaria(), recuperado.getTarifaDiaria())
        );
    }
}
