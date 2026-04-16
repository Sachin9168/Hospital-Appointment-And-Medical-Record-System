package com.hospitalmanagement.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.hospitalmanagement.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ResponseStructure<String>> noResourceFoundException(NoResourceFoundException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ResponseStructure<String>> dataIntegrityViolationException(
			DataIntegrityViolationException exception) {
		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.CONFLICT.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.CONFLICT);

	}

}
