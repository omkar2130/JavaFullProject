package com.om.hotel.services;

import com.om.hotel.entities.Hotel;

import java.util.List;

public interface IHotelService {
    Hotel createHotel(Hotel hotel);
    List<Hotel> getAllHotels();
    Hotel getHotel(String hotelId);
}
