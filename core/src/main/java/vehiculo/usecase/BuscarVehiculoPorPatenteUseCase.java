package vehiculo.usecase;

import vehiculo.exception.VehiculoNoEncontradoException;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;

public class BuscarVehiculoPorPatenteUseCase implements BuscarVehiculoPorPatenteInput {

    private final BuscarVehiculoPorPatenteRepository buscarVehiculoPorPatenteRepository;

    public BuscarVehiculoPorPatenteUseCase(
            BuscarVehiculoPorPatenteRepository buscarVehiculoPorPatenteRepository
    ) {
        this.buscarVehiculoPorPatenteRepository = buscarVehiculoPorPatenteRepository;
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) {
        return buscarVehiculoPorPatenteRepository.buscarPorPatente(patente)
                .orElseThrow(() -> new VehiculoNoEncontradoException(
                        "No se encontró un vehículo con la patente " + patente
                ));
    }
}
