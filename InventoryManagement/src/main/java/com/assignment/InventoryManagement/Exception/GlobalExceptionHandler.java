package com.assignment.InventoryManagement.Exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoryNotFound.class)
    public ResponseEntity<Map<String,Object>> handleCategoryNotFound(CategoryNotFound categoryNotFound, HttpServletRequest rq){
        Map<String,Object>errors=new HashMap<>();
        errors.put("timestamp", LocalDateTime.now());
        errors.put("message",categoryNotFound.getMessage());
        errors.put("path",rq.getRequestURI());

        return new ResponseEntity<>(errors,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateName.class)
    public ResponseEntity<Map<String,Object>> duplicateName(DuplicateName duplicateName,HttpServletRequest rq){
        Map<String,Object>error=new HashMap<>();
        error.put("timestamp",LocalDateTime.now());
        error.put("message",duplicateName.getMessage());
        error.put("path",rq.getRequestURI());

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductNotFound.class)
    public ResponseEntity<Map<String,Object>>handleProductNotFound(ProductNotFound productNotFound,HttpServletRequest rq){
        Map<String,Object>error=new HashMap<>();
        error.put("timestamp",LocalDateTime.now());
        error.put("messae",productNotFound.getMessage());
        error.put("path",rq.getRequestURI());

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest rq) {
        Map<String, Object>error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", rq.getRequestURI());

        Map<String, String> er = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e ->
                er.put(e.getField(), e.getDefaultMessage())
        );
        error.put("errors", er);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String,Object>>handleConstraint(ConstraintViolationException ex,HttpServletRequest rq){
        Map<String,Object>map=new HashMap<>();
        map.put("timestamp",LocalDateTime.now());
        map.put("path",rq.getRequestURI());
        
        Map<String,String>er=new HashMap<>();
        ex.getConstraintViolations().forEach(cv->
        {
            String field=cv.getPropertyPath().toString();
            field=field.contains(".")?field.substring(field.lastIndexOf(".")+1):field;
            er.put(field,cv.getMessage());
        });
        map.put("errors",er);
        return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);
    }

}
