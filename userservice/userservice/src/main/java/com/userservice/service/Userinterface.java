package com.userservice.service;

import com.userservice.entity.User;

import java.util.List;

public interface Userinterface {

    public User updateUser (User user);
    public List<User> getAllUser();
    public User updateUserRoleBYAdmin(User user);
    public User addNewUser(User user);
    public User  getUserById(Long id);
}
