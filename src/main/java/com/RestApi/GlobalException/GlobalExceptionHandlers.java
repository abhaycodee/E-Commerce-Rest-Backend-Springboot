package com.RestApi.GlobalException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.RestApi.CustomException.ProductNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandlers {
	

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String, Object>> productNotFoundException(ProductNotFoundException ex)
	{
		
		// 1. Extract the values (You were doing this correctly)
	    String message = ex.getMessage();
	    HttpStatus status = ex.getStatus();
	    LocalDateTime timestamp = ex.getTimestamp();
	    
	    // 2. Put them into a Map (This creates the clean JSON structure)
	    Map<String, Object> responseBody = new HashMap<>();
	    responseBody.put("message", message);
	    responseBody.put("status", status.value());
	    responseBody.put("timestamp", timestamp);

	    // 3. Return a ResponseEntity (This wraps the data + the status code)
	    return new ResponseEntity<>(responseBody, status);
	
		
	}
	
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleValidationException(MethodArgumentNotValidException ex)
	{
		
		
	Map<String, String> errors=new HashMap<String, String>();
	
	
	// Loop through all the fields that failed validation
    for (FieldError error : ex.getBindingResult().getFieldErrors()) {
        // Key: "price", Value: "Price must be greater than zero"
        errors.put(error.getField(), error.getDefaultMessage());
    }
    
    return errors;
		
		
		
	}
	
	
	

}
