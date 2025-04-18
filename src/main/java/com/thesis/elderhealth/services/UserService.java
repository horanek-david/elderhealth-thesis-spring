package com.thesis.elderhealth.services;

import org.springframework.stereotype.Service;

import com.thesis.elderhealth.dto.UserDTO;
import com.thesis.elderhealth.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDTO getUserById(Long id){
        return userRepository.findById(id).map(user -> new UserDTO(user.getId(), 
        user.getUserName(), user.getPassword(), user.getEmail(), user.getFullName())).orElse(null);
    }
}
