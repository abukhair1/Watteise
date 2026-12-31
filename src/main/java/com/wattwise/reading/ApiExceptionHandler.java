package com.wattwise.reading;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(DuplicateReadingException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> duplicate(DuplicateReadingException ex){return Map.of("error","DUPLICATE_READING","message",ex.getMessage());}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> validation(MethodArgumentNotValidException ex){
        List<String> errors=ex.getBindingResult().getFieldErrors().stream()
            .map(e->e.getField()+": "+e.getDefaultMessage()).toList();
        return Map.of("error","VALIDATION_ERROR","messages",errors);
    }
}
