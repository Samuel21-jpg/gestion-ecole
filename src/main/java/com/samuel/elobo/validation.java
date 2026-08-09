package com.samuel.elobo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.validation.FieldError;
import java.util.*;

@RestControllerAdvice
public class validation{
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> observation(MethodArgumentNotValidException ex){
        Map<String,String> liste= new HashMap<>();
        for(FieldError erreur: ex.getBindingResult().getFieldErrors()){
            liste.put(erreur.getField(), erreur.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(liste);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>> runt(RuntimeException de){
        return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body(Map.of("erreur",de.getMessage()));
    }
}