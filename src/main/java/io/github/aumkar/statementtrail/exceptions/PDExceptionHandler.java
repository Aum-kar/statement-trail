package io.github.aumkar.statementtrail.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class PDExceptionHandler {
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> uniqueRowException(DataIntegrityViolationException exception) {
        Map<String, Object> exceptionObject = new HashMap<>();
        exceptionObject.put("error", "DATA_INTEGRITY_VIOLATION");
        exceptionObject.put("message", "Duplicate transaction detected");
        return ResponseEntity.badRequest().body(exceptionObject);
    }
}
