package ar.edu.undec.adapter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import vehiculo.input.RegistrarVehiculoInput;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class AdapterContextTest {

    @Autowired
    private RegistrarVehiculoInput registrarVehiculoInput;

    @Test
    void contexto_exponeCasoDeUsoDeRegistro() {
        assertNotNull(registrarVehiculoInput);
    }
}
