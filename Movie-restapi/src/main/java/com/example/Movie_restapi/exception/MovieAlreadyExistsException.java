package com.example.Movie_restapi.exception;


@SuppressWarnings("serial")
public class MovieAlreadyExistsException extends RuntimeException {
	
	 public MovieAlreadyExistsException(String message) {
	        super(message);
	    }

}