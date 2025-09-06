package com.om.user.service.controllers;


import com.om.user.service.entities.User;
import com.om.user.service.services.IUserService;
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
    @GetMapping("/getUser/{userId}")
    public User getUser(@PathVariable String userId){
        User user = userService.getUser(userId);
        LOGGER.info("Rating of the user : {} ",user);
        return user;
    }

    @GetMapping("getAllUser")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

}
