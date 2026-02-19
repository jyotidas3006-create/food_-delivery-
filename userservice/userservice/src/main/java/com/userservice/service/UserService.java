package com.userservice.service;

import com.userservice.entity.User;
import com.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements Userinterface {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User updateUser(User user) {
        return  userRepo.findByEmail(user.getEmail())
                .map(newuser ->{
                    newuser.setFullName(user.getFullName());
                    newuser.setPhone(user.getPhone());
                    return userRepo.save(newuser);
                })
                .orElseThrow(() ->
                        new UsernameNotFoundException(user.getEmail())
                );


    }

    @Override
    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public User updateUserRoleBYAdmin(User user) {
        return  userRepo.findByEmail(user.getEmail())
                .map(newuser ->{
                    newuser.setRole(user.getRole());
                    return userRepo.save(newuser);
                })
                .orElseThrow(() ->
                        new UsernameNotFoundException(user.getEmail())
                );


    }


    @Override
    public User addNewUser(User user) {
        return null;
    }

    @Override
    public User getUserById(Long id) {
        return null;
    }

}
