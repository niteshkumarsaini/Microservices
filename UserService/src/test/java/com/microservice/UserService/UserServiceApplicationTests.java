package com.microservice.UserService;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.microservice.UserService.External.Services.RatingService;
import com.microservice.UserService.Helper.Rating;


class UserServiceApplicationTests {

//	@Test
//	void contextLoads() {
//	}

//	@Autowired
//	private RatingService ratingService;
//
//	@Test
//	void saveRating(){
//		Rating rating=new Rating();
//		rating.setUserId(UUID.randomUUID().toString());
//		rating.setHotelId(UUID.randomUUID().toString());
//		rating.setRating(8);
//		rating.setFeedback("This is created using Feign Client");
//		ratingService.saveRating(rating);
//
//	}
}
