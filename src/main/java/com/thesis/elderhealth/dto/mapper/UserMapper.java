package com.thesis.elderhealth.dto.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.thesis.elderhealth.dto.UserDTO;
import com.thesis.elderhealth.models.User;

@Component
public class UserMapper {

    public static UserDTO toDto(User user){
        return new UserDTO(user.getId(), user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted());
    }

    public static User toEntity(UserDTO user){
        return new User(user.getId(), user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted());
    }

    public static UserDTO toDtoWithoutId(User user){
        return new UserDTO(0L, user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted());
    }

    public static User toEntityWithoutId(UserDTO user){
        return new User(0L, user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted());
    }

    public static List<UserDTO> toDtoList(List<User> users){
        return users.stream().map(user -> new UserDTO(user.getId(), user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted())).collect(Collectors.toList());
    }

    public static List<User> toEntityList(List<UserDTO> users){
        return users.stream().map(user -> new User(user.getId(), user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted())).collect(Collectors.toList());
    }

    public static List<UserDTO> toDtoListWithoutId(List<User> users){
        return users.stream().map(user -> new UserDTO(0L, user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted())).collect(Collectors.toList());
    }

    public static List<User> toEntityListWithoutId(List<UserDTO> users){
        return users.stream().map(user -> new User(0L, user.getUserName(), user.getPassword(), user.getEmail(),
                                user.getFullName(), user.getRole(), user.getBirthdate(), user.getIsDeleted())).collect(Collectors.toList());
    }
    
}
