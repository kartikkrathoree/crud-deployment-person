package com.example.crud_deployment.error;

public class PersonNotFound extends RuntimeException {

	public static final long serialVersionUID = 1L;


	public PersonNotFound(String message) {
		super(message);
		
	}

	
	

}
