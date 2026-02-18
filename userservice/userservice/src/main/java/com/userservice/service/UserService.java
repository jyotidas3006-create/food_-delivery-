package com.userservice.service;

import com.userservice.entity.User;
import com.userservice.repository.UserRepository;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@NoArgsConstructor
public class UserService implements Userinterface{
    private  UserRepository userRepository;

    @Override
    public User addNewUser(User user) {

        return null;
    }

    @Override
    public List<User> getAllUser(User user) {
        return List.of();
    }

    @Override
    public User getUserById(Long id) {
        return null;
    }

    @Override
    public List<User> UpdateUser(User user) {
        return List.of();
    }
}
