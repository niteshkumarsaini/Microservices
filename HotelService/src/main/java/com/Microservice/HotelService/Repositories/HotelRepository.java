package com.Microservice.HotelService.Repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.Microservice.HotelService.Entities.Hotel;

@Repository
public interface HotelRepository extends MongoRepository<Hotel, String>{

}
