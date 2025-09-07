package com.ecommerce.project.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.project.payload.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	 @ExceptionHandler(ResponseStatusException.class)
	    public ResponseEntity<APIResponse> handleResponseStatusException(ResponseStatusException exception) {
	        APIResponse apiResponse = new APIResponse();
	        apiResponse.setMessage(exception.getReason());
	        apiResponse.setStatus(false);
	        return new ResponseEntity<>(apiResponse, exception.getStatusCode());
	    }

	    @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<APIResponse> resourceNotFoundException(ResourceNotFoundException exception) {
	        APIResponse apiResponse = new APIResponse();
	        apiResponse.setMessage(exception.getMessage());
	        apiResponse.setStatus(false);
	        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(APIException.class)
	    public ResponseEntity<APIResponse> apiException(APIException exception) {
	        APIResponse apiResponse = new APIResponse();
	        apiResponse.setMessage(exception.getMessage());
	        apiResponse.setStatus(false);
	        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<APIResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
	        Map<String, String> errors = new HashMap<>();

	        exception.getBindingResult().getAllErrors().forEach(err -> {
	            String fieldName = ((FieldError) err).getField();
	            String errorMessage = err.getDefaultMessage();
	            errors.put(fieldName, errorMessage);
	        });

	        APIResponse apiResponse = new APIResponse();
	        apiResponse.setMessage("Validation failed");
	        apiResponse.setStatus(false);

	        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<APIResponse> handleGenericException(Exception exception) {
	        APIResponse apiResponse = new APIResponse();
	        apiResponse.setMessage("Internal Server Error: " + exception.getMessage());
	        apiResponse.setStatus(false);
	        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	    }

}
