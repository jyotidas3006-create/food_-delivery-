package com.userservice.controller;


import com.userservice.entity.User;
import com.userservice.service.Userinterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private Userinterface userInterface;

    @PutMapping("/addUser")
    public ResponseEntity<User> saveUser(@RequestBody User user){
        User newUser= userInterface.updateUser(user);
        return ResponseEntity.ok(newUser);
    }

    @GetMapping("/getUser")
    public ResponseEntity<List<User>> getUser(){
        List<User> newUser= userInterface.getAllUser();
        return ResponseEntity.ok(newUser);
    }
}