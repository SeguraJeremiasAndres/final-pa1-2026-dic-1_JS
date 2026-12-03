package ar.edu.undec.adapter.handler;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import vehiculo.exception.CampoObligatorioException;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.exception.VehiculoNoEncontradoException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeneralExceptionHandlerTest {

    private final GeneralExceptionHandler handler = new GeneralExceptionHandler();

    @Test
    void vehiculoInvalido_retorna400() {
        ResponseEntity<String> respuesta =
                handler.handlerVehiculoInvalido(new CampoObligatorioException("patente requerida"));

        assertEquals(HttpStatus.BAD_REQUEST, respuesta.getStatusCode());
    }

    @Test
    void vehiculoDuplicado_retorna409() {
        ResponseEntity<String> respuesta =
                handler.handlerVehiculoDuplicado(new VehiculoDuplicadoException("patente duplicada"));

        assertEquals(HttpStatus.CONFLICT, respuesta.getStatusCode());
    }

    @Test
    void vehiculoNoEncontrado_retorna404() {
        ResponseEntity<String> respuesta =
                handler.handlerVehiculoNoEncontrado(new VehiculoNoEncontradoException("no encontrado"));

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
    }
}
