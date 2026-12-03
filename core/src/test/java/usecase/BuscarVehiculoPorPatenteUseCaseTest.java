package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.exception.VehiculoNoEncontradoException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.usecase.BuscarVehiculoPorPatenteUseCase;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteUseCaseTest {

    @Mock
    private BuscarVehiculoPorPatenteRepository buscarVehiculoPorPatenteRepository;

    @InjectMocks
    private BuscarVehiculoPorPatenteUseCase buscarVehiculoPorPatenteUseCase;

    @Test
    void buscarPorPatente_conVehiculoExistente_retornaVehiculo() {
        Vehiculo vehiculo = vehiculoValido();
        when(buscarVehiculoPorPatenteRepository.buscarPorPatente("AB123CD"))
                .thenReturn(Optional.of(vehiculo));

        Vehiculo resultado = buscarVehiculoPorPatenteUseCase.buscarPorPatente("AB123CD");

        assertSame(vehiculo, resultado);
        verify(buscarVehiculoPorPatenteRepository).buscarPorPatente("AB123CD");
    }

    @Test
    void buscarPorPatente_conPatenteInexistente_lanzaVehiculoNoEncontradoException() {
        when(buscarVehiculoPorPatenteRepository.buscarPorPatente("AB123CD"))
                .thenReturn(Optional.empty());

        VehiculoNoEncontradoException excepcion = assertThrows(
                VehiculoNoEncontradoException.class,
                () -> buscarVehiculoPorPatenteUseCase.buscarPorPatente("AB123CD")
        );

        assertTrue(excepcion.getMessage().contains("patente"));
        verify(buscarVehiculoPorPatenteRepository).buscarPorPatente("AB123CD");
    }

    private Vehiculo vehiculoValido() {
        return Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );
    }
}
