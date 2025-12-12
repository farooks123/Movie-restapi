package com.example.Movie_restapi.exception;


@SuppressWarnings("serial")
public class NoMoviesFoundException extends RuntimeException {
	
	 public NoMoviesFoundException(String message) {
	        super(message);
	    }

}