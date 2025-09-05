package com.om.user.service.feignclients;


import com.om.user.service.dtos.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(url = "http://localhost:8084/v1",name = "RatingService")
public interface IRatingFeignClinet {

    @GetMapping("/getAllRatingsOfUser/{userId}")
    public List<Rating> getAllRatingsOfUser(@PathVariable String userId);
}
