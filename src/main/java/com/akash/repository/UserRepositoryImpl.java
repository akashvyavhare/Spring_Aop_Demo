package com.akash.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.akash.exception.UserNotFoundException;
import com.akash.model.User;

@Repository
public class UserRepositoryImpl  implements UserRepository{
	
	List<User> userList =  List.of(
			new User(101, "Akash", "Pune"),
			new User(102, "Vishal", "Mumbai"),
			new User(103, "Ram", "Delhi"),
			new User(104, "Sham", "Pune")
			);

	@Override
	public User getUserByUserId(Integer userId) {
		return userList.stream().filter(u->u.getUserId()==userId).findFirst().orElseThrow(() ->  new UserNotFoundException("User Not Found Of ID - "+ userId));
		 
	}

	@Override
	public User saveNewUser(User user) {
		userList.add(user);
		return userList.get(user.getUserId());
	}

	@Override
	public User updateUser(User user) {
		User oldUser = userList.get(user.getUserId());
		oldUser = user;
		userList.remove(0);
		return null;
	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

}
