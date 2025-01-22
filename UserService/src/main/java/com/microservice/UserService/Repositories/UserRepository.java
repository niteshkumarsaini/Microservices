package com.microservice.UserService.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.UserService.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    public User findByUserId(String userId);
    

	

}
