package com.om.user.service.services.impl;

import com.om.user.service.dtos.Rating;
import com.om.user.service.entities.User;
import com.om.user.service.exceptions.UserNotFoundCustomException;
import com.om.user.service.feignclients.IHotelFeignClient;
import com.om.user.service.feignclients.IRatingFeignClinet;
import com.om.user.service.repositories.UserRepository;
import com.om.user.service.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    IRatingFeignClinet ratingFeignClient;

    @Autowired
    IHotelFeignClient hotelFeignClient;


    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundCustomException("User Not found in database"));
        List<Rating> ratings = ratingFeignClient.getAllRatingsOfUser(userId);
        List<Rating> ratingsWithHotel=new ArrayList<>();
        for(Rating rating: ratings){
            rating.setHotel(hotelFeignClient.getHotel(rating.getHotelId()));
            ratingsWithHotel.add(rating);

        }
        user.setRating(ratingsWithHotel);


        return user;
    }
}
