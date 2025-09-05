package com.om.user.service.dtos;

import lombok.Data;

import java.util.List;

@Data
public class Rating {

    private String ratingId;
    private String userId;
    private  String hotelId;
    private int rating;
    private String feedback;
    private Hotel hotel;
}
