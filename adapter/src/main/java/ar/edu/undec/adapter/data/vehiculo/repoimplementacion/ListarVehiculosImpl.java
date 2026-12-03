package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ListarVehiculosImpl implements ListarVehiculosRepository {

    private final VehiculoRepositoryJpa vehiculoRepositoryJpa;
    private final VehiculoDataMapper vehiculoDataMapper;

    public ListarVehiculosImpl(VehiculoRepositoryJpa vehiculoRepositoryJpa,
                               VehiculoDataMapper vehiculoDataMapper) {
        this.vehiculoRepositoryJpa = vehiculoRepositoryJpa;
        this.vehiculoDataMapper = vehiculoDataMapper;
    }

    @Override
    public List<Vehiculo> listarTodos() {
        try {
            List<Vehiculo> vehiculos = new ArrayList<>();
            for (VehiculoEntity entity : vehiculoRepositoryJpa.findAll()) {
                vehiculos.add(vehiculoDataMapper.toDomain(entity));
            }
            return vehiculos;
        } catch (DataAccessException exception) {
            throw new DataBaseException("Error al listar vehículos en la base de datos", exception);
        }
    }
}
