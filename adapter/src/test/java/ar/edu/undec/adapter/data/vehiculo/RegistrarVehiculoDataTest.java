package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.RegistrarVehiculoImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoDataTest {

    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private RegistrarVehiculoImpl registrarVehiculoImpl;

    @Test
    void guardar_ProcesoCorrecto_DevuelveVehiculoGuardado() {
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);

        when(vehiculoDataMapper.toEntity(vehiculoCore)).thenReturn(entity);
        when(vehiculoRepositoryJpa.save(entity)).thenReturn(entity);
        when(vehiculoDataMapper.toDomain(entity)).thenReturn(vehiculoCore);

        Vehiculo resultado = registrarVehiculoImpl.guardar(vehiculoCore);

        assertNotNull(resultado);
        assertEquals(vehiculoCore.getPatente(), resultado.getPatente());
        verify(vehiculoRepositoryJpa).save(any(VehiculoEntity.class));
    }

    @Test
    void existsByPatente_conPatenteExistente_retornaTrue() {
        when(vehiculoRepositoryJpa.existsByPatente("AB123CD")).thenReturn(true);

        assertTrue(registrarVehiculoImpl.existsByPatente("AB123CD"));

        verify(vehiculoRepositoryJpa).existsByPatente("AB123CD");
    }

    @Test
    void existsByPatente_conPatenteInexistente_retornaFalse() {
        when(vehiculoRepositoryJpa.existsByPatente("AB123CD")).thenReturn(false);

        assertFalse(registrarVehiculoImpl.existsByPatente("AB123CD"));

        verify(vehiculoRepositoryJpa).existsByPatente("AB123CD");
    }

    @Test
    void existsByPatente_conFallaDeBaseDeDatos_lanzaDataBaseExceptionConCausa() {
        DataAccessResourceFailureException causa =
                new DataAccessResourceFailureException("database unavailable");
        when(vehiculoRepositoryJpa.existsByPatente("AB123CD")).thenThrow(causa);

        DataBaseException excepcion = assertThrows(
                DataBaseException.class,
                () -> registrarVehiculoImpl.existsByPatente("AB123CD")
        );

        assertEquals(causa, excepcion.getCause());
    }

    @Test
    void guardar_conFallaDeBaseDeDatos_lanzaDataBaseExceptionConCausa() {
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        DataAccessResourceFailureException causa =
                new DataAccessResourceFailureException("database unavailable");
        when(vehiculoDataMapper.toEntity(vehiculoCore)).thenReturn(FactoryVehiculoAdapter.sampleEntity(1));
        when(vehiculoRepositoryJpa.save(any(VehiculoEntity.class))).thenThrow(causa);

        DataBaseException excepcion = assertThrows(
                DataBaseException.class,
                () -> registrarVehiculoImpl.guardar(vehiculoCore)
        );

        assertEquals(causa, excepcion.getCause());
        verify(vehiculoDataMapper, never()).toDomain(any(VehiculoEntity.class));
    }
}
