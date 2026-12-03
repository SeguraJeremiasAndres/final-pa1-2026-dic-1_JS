package ar.edu.undec.adapter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.input.RegistrarVehiculoInput;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class AdapterContextTest {

    @Autowired
    private RegistrarVehiculoInput registrarVehiculoInput;

    @Autowired
    private ListarVehiculosInput listarVehiculosInput;

    @Autowired
    private BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput;

    @Test
    void contexto_exponeCasosDeUsoDeVehiculo() {
        assertNotNull(registrarVehiculoInput);
        assertNotNull(listarVehiculosInput);
        assertNotNull(buscarVehiculoPorPatenteInput);
    }
}
