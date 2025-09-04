package com.om.user.service.services.impl;

import com.om.user.service.entities.User;
import com.om.user.service.exceptions.UserNotFoundCustomException;
import com.om.user.service.repositories.UserRepository;
import com.om.user.service.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    UserRepository userRepository;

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
    return userRepository.findById(userId).orElseThrow(()-> new UserNotFoundCustomException("User Not found in database" +
            ""));
    }
}
