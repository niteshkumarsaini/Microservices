package com.microservice.UserService.Impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservice.UserService.Entity.User;
import com.microservice.UserService.External.Services.HotelService;
import com.microservice.UserService.External.Services.RatingService;
import com.microservice.UserService.Helper.Hotel;
import com.microservice.UserService.Helper.Rating;
import com.microservice.UserService.Repositories.UserRepository;
import com.microservice.UserService.Services.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private HotelService hotelService;

	@Autowired
	private RatingService ratingService;

	@Autowired
	private RestTemplate restTemplate;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User createUser(User user) {
		user.setUserId(UUID.randomUUID().toString());
		return userRepository.save(user);

	}

	@Override
	public User getUser(String userId) {
		// url="localhost:8083/ratings/users/044f92f1-8c0a-4126-8c3c-d3a595027e6d"
//		 String url = "http://RATINGSERVICE/ratings/users/"+userId;
//		  Object ratingObject=restTemplate.getForObject(url,Object.class);
//		  System.out.println(ratingObject);
		// @SuppressWarnings("unchecked")
		// Rating[] ratingObject = restTemplate.getForObject(url, Rating[].class);
		// List<Rating>ratingList=Arrays.asList(ratingObject);

		// Calling using Feign Client
		List<Rating> ratings = ratingService.getRating(userId);

		// System.out.println(ratingObject);
		User user = userRepository.findByUserId(userId);
	
				ratings.stream().map(rating -> {
//
//			// get the hotel and set into rating
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
			rating.setHotel(hotel);

			// Using Rest Template
			// ResponseEntity<Hotel>
			// hotel=restTemplate.getForEntity("http://HOTELSERVICE/hotels/728885fd-8b0c-4063-a2b6-9bbfb6bc417f",
			// Hotel.class);
			// rating.setHotel(hotel.getBody());
			return rating;
		}).collect(Collectors.toList());
		user.setRating(ratings);
		return user;
	}

	@Override
	public List<User> getAllUser() {
		return userRepository.findAll();
	}

}
