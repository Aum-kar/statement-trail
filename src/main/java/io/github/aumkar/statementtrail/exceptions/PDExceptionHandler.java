package io.github.aumkar.statementtrail.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class PDExceptionHandler {
    /*
    TODO: implement a method that will handle unique_row_constraints and sends proper response object

     */

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> uniqueRowException(DataIntegrityViolationException exception) {
        Map<String, Object> exceptionObject = new HashMap<>();
        exceptionObject.put("Error class", exception.getClass());
        exceptionObject.put("Error message", exception.getMessage());
        return ResponseEntity.badRequest().body(exceptionObject);
    }
}
