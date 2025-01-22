package com.Microservice.HotelService.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Microservice.HotelService.Entities.Hotel;
import com.Microservice.HotelService.Exceptions.ResourceNotFoundException;
import com.Microservice.HotelService.Repositories.HotelRepository;
import com.Microservice.HotelService.Services.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

	@Autowired
	private HotelRepository hotelRepository;

	@Override
	public Hotel saveHotel(Hotel hotel) {
		// TODO Auto-generated method stub
		hotel.setId(UUID.randomUUID().toString());
		return hotelRepository.save(hotel);
	}

	@Override
	public Hotel getHotelById(String id) {
		// TODO Auto-generated method stub
		return hotelRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Resource not found on server"));
	}

	@Override
	public List<Hotel> getAllHotels() {

		return hotelRepository.findAll();
	}

}
