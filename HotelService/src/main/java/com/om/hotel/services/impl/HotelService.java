package com.om.hotel.services.impl;

import com.om.hotel.entities.Hotel;
import com.om.hotel.exception.HotelNotFoundException;
import com.om.hotel.repositories.IHotelRepository;
import com.om.hotel.services.IHotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelService implements IHotelService {
    @Autowired
   private IHotelRepository hotelRepository;

    @Override
    public Hotel createHotel(Hotel hotel) {
        hotel.setHotelId(UUID.randomUUID().toString());
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(String hotelId) {
        return hotelRepository.findById(hotelId).orElseThrow(()-> new HotelNotFoundException("Hotel not found with given id"));
    }
}
