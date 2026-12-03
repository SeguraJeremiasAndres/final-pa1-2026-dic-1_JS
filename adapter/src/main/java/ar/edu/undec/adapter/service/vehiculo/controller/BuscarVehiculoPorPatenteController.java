package ar.edu.undec.adapter.service.vehiculo.controller;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vehiculo.input.BuscarVehiculoPorPatenteInput;

@RestController
@RequestMapping("/vehiculos")
public class BuscarVehiculoPorPatenteController {

    private final BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput;
    private final VehiculoServiceMapper vehiculoServiceMapper;

    public BuscarVehiculoPorPatenteController(
            BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput,
            VehiculoServiceMapper vehiculoServiceMapper
    ) {
        this.buscarVehiculoPorPatenteInput = buscarVehiculoPorPatenteInput;
        this.vehiculoServiceMapper = vehiculoServiceMapper;
    }

    @GetMapping("/{patente}")
    public ResponseEntity<VehiculoDTO> buscar(@PathVariable("patente") String patente) {
        VehiculoDTO vehiculo = vehiculoServiceMapper.toDto(
                buscarVehiculoPorPatenteInput.buscarPorPatente(patente)
        );
        return ResponseEntity.ok(vehiculo);
    }
}
