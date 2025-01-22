package com.Microservice.RatingService.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Microservice.RatingService.Entities.Rating;
import com.Microservice.RatingService.Services.RatingService;

@RestController
@RequestMapping("ratings")
public class RatingController {

	@Autowired
	private RatingService ratingService;

	public RatingController(RatingService ratingService) {
		this.ratingService = ratingService;
	}

	@PostMapping()
	public ResponseEntity<Rating> create(@RequestBody Rating rating) {
		return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.createRating(rating));
	}

	@GetMapping()
	public ResponseEntity<List<Rating>> getAllRatings() {
		return ResponseEntity.ok(ratingService.getRatings());
	}

	@GetMapping("/{ratingId}")
	public ResponseEntity<Rating> getRatingById(@PathVariable("ratingId") String ratingId) {
		return ResponseEntity.ok(ratingService.getRatingById(ratingId));
	}

	@GetMapping("/users/{userId}")
	public ResponseEntity<List<Rating>> getRatingByUserId(@PathVariable("userId")String userId){
		return ResponseEntity.ok(ratingService.getRatingByUserId(userId));

	}






}
