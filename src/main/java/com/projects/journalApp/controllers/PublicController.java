package com.projects.journalApp.controllers;

import com.projects.journalApp.entity.User;
import com.projects.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    UserService userService;

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.saveNewUser(user);
        return new ResponseEntity<>("User Created Successfully", HttpStatus.CREATED);
    }
}
