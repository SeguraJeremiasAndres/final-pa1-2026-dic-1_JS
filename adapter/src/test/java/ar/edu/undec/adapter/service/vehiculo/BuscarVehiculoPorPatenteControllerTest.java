package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import ar.edu.undec.adapter.service.vehiculo.controller.BuscarVehiculoPorPatenteController;
import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.modelo.Vehiculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteControllerTest {

    @Mock
    private BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput;

    @Mock
    private VehiculoServiceMapper vehiculoServiceMapper;

    @InjectMocks
    private BuscarVehiculoPorPatenteController buscarVehiculoPorPatenteController;

    @Test
    void buscar_conVehiculoExistente_retorna200YVehiculoMapeado() {
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        VehiculoDTO dto = FactoryVehiculoAdapter.sampleDTO(1);
        when(buscarVehiculoPorPatenteInput.buscarPorPatente("AB101CD")).thenReturn(vehiculo);
        when(vehiculoServiceMapper.toDto(vehiculo)).thenReturn(dto);

        ResponseEntity<VehiculoDTO> respuesta =
                buscarVehiculoPorPatenteController.buscar("AB101CD");

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(dto, respuesta.getBody());
        verify(buscarVehiculoPorPatenteInput).buscarPorPatente("AB101CD");
        verify(vehiculoServiceMapper).toDto(vehiculo);
    }
}
