package br.com.caio.freestyleapi.exceptions;

import br.com.caio.freestyleapi.dtos.Error;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CartException.class)
    public ResponseEntity<Error> cartExceptionHandler(CartException ex) {

        Error error = new Error(ex.getMessage());
        return ResponseEntity.status(ex.getCode()).body(error);
    }

    @ExceptionHandler(CategoryException.class)
    public ResponseEntity<Error> CategoryExceptionHandler(CategoryException ex) {

        Error error = new Error(ex.getMessage());
        return ResponseEntity.status(ex.getCode()).body(error);
    }

    @ExceptionHandler(CustomerException.class)
    public ResponseEntity<Error> customerExceptionHandler(CustomerException ex) {

        Error error = new Error(ex.getMessage());
        return ResponseEntity.status(ex.getCode()).body(error);
    }

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<Error> productExceptionHandler(ProductException ex) {

        Error error = new Error(ex.getMessage());
        return ResponseEntity.status(ex.getCode()).body(error);
    }

    @ExceptionHandler(UserException.class)
    public ResponseEntity<Error> userExceptionHandler(UserException ex) {

        Error error = new Error(ex.getMessage());
        return ResponseEntity.status(ex.getCode()).body(error);
    }
}
