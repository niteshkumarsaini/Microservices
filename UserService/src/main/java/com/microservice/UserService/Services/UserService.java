package com.microservice.UserService.Services;

import java.util.List;

import com.microservice.UserService.Entity.User;

public interface UserService {
	public User createUser(User user);
	public User getUser(String userId);
	public List<User>getAllUser();	

}
