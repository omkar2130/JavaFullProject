package com.om.rating.services;

import com.om.rating.entities.Rating;

import java.util.List;

public interface IRatingService {

    Rating createRating(Rating rating);
    List<Rating> getAllRating();
    List<Rating> getAllRatingByUserId(String userId);
    List<Rating> getAllRatingByHotelId(String hotelId);
}
