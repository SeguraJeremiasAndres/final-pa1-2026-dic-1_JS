package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.ListarVehiculosImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosDataTest {

    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private ListarVehiculosImpl listarVehiculosImpl;

    @Test
    void listarTodos_conVehiculosRegistrados_retornaVehiculosMapeados() {
        List<VehiculoEntity> entities = List.of(
                FactoryVehiculoAdapter.sampleEntity(1),
                FactoryVehiculoAdapter.sampleEntity(2)
        );
        List<Vehiculo> vehiculos = List.of(
                FactoryVehiculoAdapter.sampleCore(1),
                FactoryVehiculoAdapter.sampleCore(2)
        );
        when(vehiculoRepositoryJpa.findAll()).thenReturn(entities);
        when(vehiculoDataMapper.toDomain(entities.get(0))).thenReturn(vehiculos.get(0));
        when(vehiculoDataMapper.toDomain(entities.get(1))).thenReturn(vehiculos.get(1));

        List<Vehiculo> resultado = listarVehiculosImpl.listarTodos();

        assertEquals(vehiculos, resultado);
        verify(vehiculoRepositoryJpa).findAll();
    }

    @Test
    void listarTodos_sinVehiculosRegistrados_retornaListaVacia() {
        when(vehiculoRepositoryJpa.findAll()).thenReturn(List.of());

        List<Vehiculo> resultado = listarVehiculosImpl.listarTodos();

        assertEquals(List.of(), resultado);
        verify(vehiculoRepositoryJpa).findAll();
    }

    @Test
    void listarTodos_conFallaDeBaseDeDatos_lanzaDataBaseExceptionConCausa() {
        DataAccessResourceFailureException causa =
                new DataAccessResourceFailureException("database unavailable");
        when(vehiculoRepositoryJpa.findAll()).thenThrow(causa);

        DataBaseException excepcion = assertThrows(
                DataBaseException.class,
                () -> listarVehiculosImpl.listarTodos()
        );

        assertSame(causa, excepcion.getCause());
    }
}
