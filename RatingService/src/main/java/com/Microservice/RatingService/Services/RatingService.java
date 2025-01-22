package com.Microservice.RatingService.Services;

import java.util.List;

import com.Microservice.RatingService.Entities.Rating;

public interface RatingService {
	
	Rating createRating(Rating rating);
	List<Rating> getRatings();
	Rating getRatingById(String id);
	List<Rating> getRatingByUserId(String userId);


}
