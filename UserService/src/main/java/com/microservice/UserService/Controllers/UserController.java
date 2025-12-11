package com.microservice.UserService.Controllers;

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

import com.microservice.UserService.Entity.User;
import com.microservice.UserService.Okta.OktaUserService;
import com.microservice.UserService.Services.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RequestMapping("/users")
@RestController
public class UserController {

	@Autowired
	private OktaUserService oktaUserService;

	@Autowired
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;

	}

	@PostMapping
	public ResponseEntity<?> createUser(@RequestBody User user) {

		User user1 = userService.createUser(user);

		return ResponseEntity.status(HttpStatus.CREATED).body(user1);

	}

	@GetMapping("/{userId}")
	// Circuit Breaker
//	@CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback") 
	// Retry
//	@Retry(name = "ratingHotelRetry",fallbackMethod = "ratingHotelFallback")

	@RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
	public ResponseEntity<?> getUser(@PathVariable("userId") String userId) {
		System.out.println("Request send...");
		User user = userService.getUser(userId);
		return ResponseEntity.ok(user);

	}

	// Fallback Function for the Circuitbreaker
	public ResponseEntity<?> ratingHotelFallback(String userId, Exception ex) {
		System.out.println("Some Service is down.");
		User user = User.builder().email("nitesh@temp.com").name("Nitesh Kumar").about("This is Temporary User.")
				.build();
//		System.out.println(ex);
		ex.printStackTrace();
		return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Rate limit exceeded. Please try again later.");

	}

//	@GetMapping
//	public ResponseEntity<?>getUsers(){
//		List<User> users=userService.getAllUser();
//		return ResponseEntity.ok(users);
//		
//	}

	@GetMapping
	public ResponseEntity<?> getUsers() {
//		List<User> users=userService.getAllUser();
//		return ResponseEntity.ok(users);

		String response = oktaUserService.createUser();
		return ResponseEntity.ok(response);

	}

}
