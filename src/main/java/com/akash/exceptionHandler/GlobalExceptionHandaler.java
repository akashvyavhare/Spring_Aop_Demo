package com.akash.exceptionHandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.akash.exception.UserNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandaler {

	@ExceptionHandler
	public ResponseEntity<Map<String, Object>> userNotFound(UserNotFoundException notFoundException)
	{
		Map<String, Object> responce = new HashMap<>();
		responce.put("status", true);
		responce.put("statusCode", 404);
		responce.put("Message", notFoundException.getMessage());
		return ResponseEntity.ok(responce);
	}
	
}
