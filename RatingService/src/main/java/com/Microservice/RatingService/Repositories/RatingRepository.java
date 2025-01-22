package com.Microservice.RatingService.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Microservice.RatingService.Entities.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, String>{

    public List<Rating> findRatingByUserId(String userId);


}
