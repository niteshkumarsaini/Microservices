package com.Microservice.RatingService.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Microservice.RatingService.Entities.Rating;
import com.Microservice.RatingService.Exception.ResourceNotFoundException;
import com.Microservice.RatingService.Repositories.RatingRepository;
import com.Microservice.RatingService.Services.RatingService;

@Service
public class RatingServiceImpl implements RatingService{
	
	@Autowired
	private RatingRepository ratingRepository;
	
	@Override
	public Rating createRating(Rating rating) {
		rating.setId(UUID.randomUUID().toString());
		System.out.println(rating);
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> getRatings() {	
		return ratingRepository.findAll();
	}

	@Override
	public Rating getRatingById(String id) {
		return ratingRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource not found on Server"));
	}

	@Override
	public List<Rating> getRatingByUserId(String userId) {
		List<Rating> rating=ratingRepository.findRatingByUserId(userId);
		if(rating==null){
			throw new ResourceNotFoundException("No Rating Exist with this userId");
		}
		return rating;
	}

}
