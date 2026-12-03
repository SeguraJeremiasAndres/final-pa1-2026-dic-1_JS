package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.BuscarVehiculoPorPatenteImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteDataTest {

    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private BuscarVehiculoPorPatenteImpl buscarVehiculoPorPatenteImpl;

    @Test
    void buscarPorPatente_conVehiculoExistente_retornaVehiculoMapeado() {
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        when(vehiculoRepositoryJpa.findByPatente("AB101CD")).thenReturn(Optional.of(entity));
        when(vehiculoDataMapper.toDomain(entity)).thenReturn(vehiculo);

        Optional<Vehiculo> resultado = buscarVehiculoPorPatenteImpl.buscarPorPatente("AB101CD");

        assertTrue(resultado.isPresent());
        assertSame(vehiculo, resultado.orElseThrow());
        verify(vehiculoRepositoryJpa).findByPatente("AB101CD");
    }

    @Test
    void buscarPorPatente_conPatenteInexistente_retornaVacio() {
        when(vehiculoRepositoryJpa.findByPatente("AB101CD")).thenReturn(Optional.empty());

        Optional<Vehiculo> resultado = buscarVehiculoPorPatenteImpl.buscarPorPatente("AB101CD");

        assertFalse(resultado.isPresent());
        verify(vehiculoRepositoryJpa).findByPatente("AB101CD");
    }

    @Test
    void buscarPorPatente_conFallaDeBaseDeDatos_lanzaDataBaseExceptionConCausa() {
        DataAccessResourceFailureException causa =
                new DataAccessResourceFailureException("database unavailable");
        when(vehiculoRepositoryJpa.findByPatente("AB101CD")).thenThrow(causa);

        DataBaseException excepcion = assertThrows(
                DataBaseException.class,
                () -> buscarVehiculoPorPatenteImpl.buscarPorPatente("AB101CD")
        );

        assertSame(causa, excepcion.getCause());
    }
}
