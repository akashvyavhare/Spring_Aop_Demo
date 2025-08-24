package com.akash.repository;

import java.util.List;

import com.akash.model.User;

public interface UserRepository {
	
	public User getUserByUserId(Integer userId);
	
	public User saveNewUser(User user);
	
	public User updateUser(User user);
	
	public List<User> getAllUsers();

}
