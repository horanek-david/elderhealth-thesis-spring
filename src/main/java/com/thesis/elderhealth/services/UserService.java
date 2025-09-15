package com.thesis.elderhealth.services;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.thesis.elderhealth.dto.LoginDTO;
import com.thesis.elderhealth.dto.UserDTO;
import com.thesis.elderhealth.dto.mapper.UserMapper;
import com.thesis.elderhealth.enums.Role;
import com.thesis.elderhealth.exceptions.UserAlreadyExistsException;
import com.thesis.elderhealth.exceptions.LoginMismatchException;
import com.thesis.elderhealth.models.User;
import com.thesis.elderhealth.repository.UserRepository;

@Service
public class UserService {
    
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(16);
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * Retrieve a user from the database by it's ID field.
     *
     * @param id The user's primary key.
     * @return A UserDTO object that contains every field that the User model has.
     */
    public UserDTO getUserById(Long id){
        User user = userRepository.findById(id).orElse(null);
        return UserMapper.toDto(user);
    }

    
    /**
     * Retrieve a user from the database by it's username field.
     *
     * @param userName The user's username (login name).
     * @return A UserDTO object that contains every field that the User model has.
     */
    public UserDTO getUserByUsername(String userName){
        User user = userRepository.findByUserName(userName).orElse(null);
        return UserMapper.toDto(user);
    }

    /**
     * Creates a new user and saves it into the database. Generates a hashed (and salted) password.
     *
     * @param user The required user details.
     * @return A UserDTO that contains every field that the User model has.
     * @exception UserAlreadyExistsException If the username or email is already used.
     */
    public UserDTO createNewUser(User user){
        String result = encoder.encode(user.getPassword());
        user.setPassword(result);
        user.setRole(Role.USER);

        try {
            User savedUser = userRepository.save(user);
            return UserMapper.toDto(savedUser);
        } catch (DataIntegrityViolationException e) {
            throw new UserAlreadyExistsException("This username or email has been registered already. Forgot your password?");
        }
    }

    /**
     * Logs the user in using the username and password.
     *
     * @param userName The user's username.
     * @param password The user's password.
     * @return A LoginDTO object that only contains the username and password. 
     * @exception LoginMismatchException If the username or password doesn't match the stored.
     */
    public LoginDTO loginByUserName(String userName, String password){
        Optional<User> user = userRepository.findByUserName(userName);
        if(encoder.matches(password, user.get().getPassword())){
            return new LoginDTO(user.get().getUserName(), user.get().getPassword());
        } 
        throw new LoginMismatchException("Username or the password is incorrect! Forgot your password?");
    }

    /**
     * Retrieve the currently logged in user by the username.
     *
     * @param userName The user's username.
     * @return A UserDTO that contains every field that the User model has.
     */
    public UserDTO getLoggedInUser(String userName){
        User user = userRepository.findByUserName(userName).orElse(null);
        return UserMapper.toDto(user);
    }

    /**
     * Change the role of the user.
     *
     * @param id The user's ID.
     * @param role The user's new role.
     * @exception RuntimeException If the user doesn't exist or there is no permisson.
     */
    public void changeRole(Long id, String role){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        switch (role.toUpperCase()) {
            case "ADMIN":
                user.setRole(Role.ADMIN);
                break;
            case "USER":
                user.setRole(Role.USER);
                break;
            default:
                throw new RuntimeErrorException(null);
        }
        userRepository.save(user);
    }

    /**
     * Change the password of the currently logged in user.
     *
     * @param userName The user's username.
     * @param password The user's password.
     * @exception RuntimeException If the user cannot be found.
     */
    public void changePassword(String userName, String password){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        user.setPassword(encoder.encode(password));
        userRepository.save(user);
    }

    /**
     * Retrieve all the user saved in the database.
     *
     * @return A List of UserDTO objects with every field the User model has.
     */
    public List<UserDTO> getAllUser(){
        List<User> users = userRepository.findAll();
        return UserMapper.toDtoList(users);
    }

    /**
     * Delete the currently logged in user.
     *
     * @param userName The user's name.
     * @exception RuntimeException If the user cannot be found.
     */
    public void deleteUser(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsDeleted(true);
        userRepository.save(user);
    }

    /**
     * Recover the user by ID.
     *
     * @param id The user's ID.
     * @exception RuntimeException If the user cannot be found.
     */
    public void recoverUser(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsDeleted(false);
        userRepository.save(user);
    }
}
