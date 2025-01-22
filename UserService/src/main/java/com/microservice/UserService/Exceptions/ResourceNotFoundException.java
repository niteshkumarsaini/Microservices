package com.microservice.UserService.Exceptions;

public class ResourceNotFoundException extends RuntimeException {
	
	public ResourceNotFoundException(String message) {
		 super(message);
	}
	
	public ResourceNotFoundException() {
		super("Resource not Found on Server");
		
	}
	
}