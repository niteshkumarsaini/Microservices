package com.Microservice.HotelService.Services;

import java.util.List;

import com.Microservice.HotelService.Entities.Hotel;

public interface HotelService {
	Hotel saveHotel(Hotel hotel);
	Hotel getHotelById(String id);
	List<Hotel> getAllHotels();
}
