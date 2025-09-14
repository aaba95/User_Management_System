package com.cjc.app.exception;

public class UserAlreadyExistException extends RuntimeException {

	public UserAlreadyExistException(String msg) {

		super(msg);
	}
}
