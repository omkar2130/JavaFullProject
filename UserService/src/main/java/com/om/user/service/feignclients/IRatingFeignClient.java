package com.om.user.service.feignclients;


import com.om.user.service.dtos.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface IRatingFeignClient {

    @GetMapping("/rating/getAllRatingsOfUser/{userId}")
    public List<Rating> getAllRatingsOfUser(@PathVariable String userId);
}
