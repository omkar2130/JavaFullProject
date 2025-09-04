package com.om.user.service.services;

import com.om.user.service.entities.User;

import java.util.List;

public interface IUserService {
    User saveUser(User user);
    List<User> getAllUser();
    User getUser(String userId);
}
