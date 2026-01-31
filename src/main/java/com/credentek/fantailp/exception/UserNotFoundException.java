package com.credentek.fantailp.exception;

public class UserNotFoundException extends RuntimeException 
{
	public UserNotFoundException(String message) 
	{
		super(message);
	}
}
