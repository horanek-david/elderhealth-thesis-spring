package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.UserDTO;
import com.thesis.elderhealth.services.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/user")
public class UserController {
    
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
    
    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id){
        UserDTO user = userService.getUserById(id);
        return user;
    }
}
