package com.Microservice.HotelService.Controllers;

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

import com.Microservice.HotelService.Entities.Hotel;
import com.Microservice.HotelService.Services.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {
	
	@Autowired
	private HotelService hotelService;
	
	public HotelController(HotelService hotelService) {
		this.hotelService=hotelService;
	}
	
	@GetMapping
	public ResponseEntity<List<Hotel>>getAll(){
		return ResponseEntity.ok(hotelService.getAllHotels());
		
	}
	@PostMapping
	public ResponseEntity<Hotel>saveHotel(@RequestBody Hotel hotel){
		return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.saveHotel(hotel));
		
	}
	@GetMapping("/{hotelId}")
	public ResponseEntity<Hotel>getHotelById(@PathVariable("hotelId") String hotelId){
		return ResponseEntity.ok(hotelService.getHotelById(hotelId));
	}
	
	
	

}
