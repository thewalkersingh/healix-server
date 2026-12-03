package com.novera.noveraserver.exception;

public class UserNotFoundException extends RuntimeException {
	
	public UserNotFoundException(String message) {
		super(message);
	}
	
	public UserNotFoundException(String message, Object id) {
		super(message + " not found with id " + id);
	}
	
	public UserNotFoundException(String message, String username) {
		super(message + " not found with id " + username);
	}
	
}