package com.akash.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.akash.model.User;
import com.akash.service.UserService;

@Controller
@RequestMapping("userService")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("user/{userId}")
	public ResponseEntity<User> getUserByUserId(@PathVariable Integer userId) {
		 User user = userService.getUserbyUserId(userId);
		 return ResponseEntity.status(HttpStatus.OK).body(user);
	}

}
