package com.userservice.service;

import com.userservice.entity.User;

import java.util.List;

public interface Userinterface {

    public User addNewUser(User user);
    public List<User> getAllUser(User user);
    public User  getUserById(Long id);
    public List<User> UpdateUser(User user);

}
