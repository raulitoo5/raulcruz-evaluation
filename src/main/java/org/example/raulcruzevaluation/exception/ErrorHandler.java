package org.example.raulcruzevaluation.exception;

import org.example.raulcruzevaluation.exception.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(EntityNotFoundException ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> handleUnprocessableEntityException(UnprocessableEntityException ex) {
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getDefaultMessage())
                .toList();

        String errorMessage = String.join(", ", errors);
        return new ResponseEntity<>(new CustomError(422, errorMessage), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<CustomError> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        return new ResponseEntity<>(new CustomError(400, ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<CustomError> handleNoResourceFoundException(NoResourceFoundException ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }


    // For all the others exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleException(Exception ex) {
        return new ResponseEntity<>(new CustomError(500, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
