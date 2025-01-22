package com.microservice.UserService.External.Services;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.microservice.UserService.Helper.Rating;

@FeignClient(name = "RATINGSERVICE")
public interface RatingService {
    @GetMapping("/ratings/users/{userId}")
    List<Rating> getRating(@PathVariable String userId);

    @PostMapping("/ratings")
    Rating saveRating(Rating rating);
    
}
