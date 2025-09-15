package org.example.raulcruzevaluation.Exception;

import org.example.raulcruzevaluation.Exception.Exceptions.NotFoundException;
import org.example.raulcruzevaluation.Exception.Exceptions.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(NotFoundException ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> handleUnprocessableEntityException(UnprocessableEntityException ex) {
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
