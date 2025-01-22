package com.Microservice.RatingService.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Microservice.RatingService.Exception.ResourceNotFoundException;
import com.Microservice.RatingService.Helper.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<APIResponse>exceptionHandler(ResourceNotFoundException ex){
		String message=ex.getMessage();
		APIResponse response=APIResponse.builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();
		return new ResponseEntity<APIResponse>(response,HttpStatus.NOT_FOUND);
	}

}
