package com.akash.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akash.model.User;
import com.akash.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	
	
	@Override
	public User getUserbyUserId(Integer userId) {
		return userRepository.getUserByUserId(userId);
	}

}
