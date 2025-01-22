package com.Microservice.HotelService.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Microservice.HotelService.Exceptions.ResourceNotFoundException;
import com.Microservice.HotelService.Helper.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<APIResponse> handleException(ResourceNotFoundException ex) {
		String message=ex.getMessage();
		APIResponse response =APIResponse.builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();
		return new ResponseEntity<APIResponse>(response,HttpStatus.NOT_FOUND);
	}
}
