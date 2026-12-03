package ar.edu.undec.adapter.handler;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.exception.FailedMapperException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.exception.VehiculoInvalidoException;
import vehiculo.exception.VehiculoNoEncontradoException;

@ControllerAdvice
public class GeneralExceptionHandler {

    @ExceptionHandler({FailedMapperException.class, DataBaseException.class})
    public ResponseEntity<String> handlerBadRequest(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoInvalidoException.class)
    public ResponseEntity<String> handlerVehiculoInvalido(VehiculoInvalidoException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoDuplicadoException.class)
    public ResponseEntity<String> handlerVehiculoDuplicado(VehiculoDuplicadoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoNoEncontradoException.class)
    public ResponseEntity<String> handlerVehiculoNoEncontrado(VehiculoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
