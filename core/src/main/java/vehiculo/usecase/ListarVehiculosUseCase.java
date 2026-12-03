package vehiculo.usecase;

import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.List;

public class ListarVehiculosUseCase implements ListarVehiculosInput {

    private final ListarVehiculosRepository listarVehiculosRepository;

    public ListarVehiculosUseCase(ListarVehiculosRepository listarVehiculosRepository) {
        this.listarVehiculosRepository = listarVehiculosRepository;
    }

    @Override
    public List<Vehiculo> listar() {
        return listarVehiculosRepository.listarTodos();
    }
}
