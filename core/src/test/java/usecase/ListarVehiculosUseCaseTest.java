package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;
import vehiculo.usecase.ListarVehiculosUseCase;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosUseCaseTest {

    @Mock
    private ListarVehiculosRepository listarVehiculosRepository;

    @InjectMocks
    private ListarVehiculosUseCase listarVehiculosUseCase;

    @Test
    void listar_conVehiculosRegistrados_retornaTodosLosVehiculos() {
        List<Vehiculo> vehiculos = List.of(
                Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                ),
                Vehiculo.factory(
                        "CD456EF",
                        "Ford",
                        LocalDate.of(2025, 5, 11),
                        TipoVehiculo.AUTO,
                        30000
                )
        );
        when(listarVehiculosRepository.listarTodos()).thenReturn(vehiculos);

        List<Vehiculo> resultado = listarVehiculosUseCase.listar();

        assertEquals(vehiculos, resultado);
        verify(listarVehiculosRepository).listarTodos();
    }

    @Test
    void listar_sinVehiculosRegistrados_retornaListaVacia() {
        when(listarVehiculosRepository.listarTodos()).thenReturn(List.of());

        List<Vehiculo> resultado = listarVehiculosUseCase.listar();

        assertEquals(List.of(), resultado);
        verify(listarVehiculosRepository).listarTodos();
    }
}
