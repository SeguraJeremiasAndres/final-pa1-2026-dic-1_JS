package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import ar.edu.undec.adapter.service.vehiculo.controller.ListarVehiculosController;
import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosControllerTest {

    @Mock
    private ListarVehiculosInput listarVehiculosInput;

    @Mock
    private VehiculoServiceMapper vehiculoServiceMapper;

    @InjectMocks
    private ListarVehiculosController listarVehiculosController;

    @Test
    void listar_conVehiculos_retorna200YVehiculosMapeados() {
        List<Vehiculo> vehiculos = List.of(FactoryVehiculoAdapter.sampleCore(1));
        VehiculoDTO dto = FactoryVehiculoAdapter.sampleDTO(1);
        when(listarVehiculosInput.listar()).thenReturn(vehiculos);
        when(vehiculoServiceMapper.toDto(vehiculos.get(0))).thenReturn(dto);

        ResponseEntity<List<VehiculoDTO>> respuesta = listarVehiculosController.listar();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(dto, respuesta.getBody().get(0));
        verify(listarVehiculosInput).listar();
        verify(vehiculoServiceMapper).toDto(vehiculos.get(0));
    }

    @Test
    void listar_sinVehiculos_retorna200ConListaVacia() {
        when(listarVehiculosInput.listar()).thenReturn(List.of());

        ResponseEntity<List<VehiculoDTO>> respuesta = listarVehiculosController.listar();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(List.of(), respuesta.getBody());
        verify(listarVehiculosInput).listar();
    }
}
