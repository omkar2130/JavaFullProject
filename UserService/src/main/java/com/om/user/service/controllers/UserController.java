package com.om.user.service.controllers;


import com.om.user.service.entities.User;
import com.om.user.service.services.IUserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.UUID;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    IUserService userService;

    private final Logger LOGGER= LoggerFactory.getLogger(UserController.class);

    @PostMapping("/createUser")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        String randomUid=UUID.randomUUID().toString();
        user.setUserId(randomUid);
        User user1 = userService.saveUser(user);
        if (Objects.nonNull(user1)) {
            return new ResponseEntity<>(user1, HttpStatus.CREATED);
        }
            return new ResponseEntity<>(user1, HttpStatus.FORBIDDEN);

    }
    int retryCount=1;
    @GetMapping("/getUser/{userId}")
   // @CircuitBreaker(name="ratingServiceFailing", fallbackMethod = "ratingFallBackMethod")
    @Retry(name="ratingServiceFailing", fallbackMethod = "ratingFallBackMethod")
   // @RateLimiter(name="userRateLimiter", fallbackMethod = "ratingFallBackMethod")
    public User getUser(@PathVariable String userId){
        LOGGER.info("Retry Count:{} ",retryCount);
        retryCount++;
        User user = userService.getUser(userId);
        LOGGER.info("Rating of the user : {} ",user);
        return user;
    }

    //FallBack Method for Retry
    public User ratingFallBackMethod(String userId, Throwable ex){
        return User.builder().userId("0000").email("contact@gmail.com").about("Failing due to service is down").build();
    }
    // Creating Fall Back Method for Circuite Breaker
//    public User ratingFallBackMethod(String userId, Throwable ex){
//        LOGGER.info("Fall Back Method is Eecuted Method is failing due to ",ex);
//        return User.builder().userId("0000").email("contact@gmail.com").about("Failing due to service is down").build();
//    }

    @GetMapping("getAllUser")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

}
