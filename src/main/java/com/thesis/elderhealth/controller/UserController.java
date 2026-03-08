package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.LoginDTO;
import com.thesis.elderhealth.dto.UserDTO;
import com.thesis.elderhealth.exceptions.RoleDoesntMatchException;
import com.thesis.elderhealth.models.User;
import com.thesis.elderhealth.services.UserService;
import com.thesis.elderhealth.utils.JwtUtil;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/user")
public class UserController {
    
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil){
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }
    
    /**
     * Retrieve a user from the database by the ID field.
     *
     * @param id The user's ID.
     * @return A UserDTO object and every field the User model has.
     */
    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id){
        UserDTO user = userService.getUserById(id);
        return user;
    }

    /**
     * Retrieve a user from the database by the Username field.
     *
     * @param username The user's username.
     * @return A UserDTO object and every field the User model has.
     */
    @GetMapping("/byuname/{userName}")
    public UserDTO getUserByUsername(@PathVariable String userName){
        UserDTO user = userService.getUserByUsername(userName);
        return user;
    }

    /**
     * Retrieve all the user registered in the database.
     *
     * @return A List of UserDTO objects.
     * @throws RoleDoesntMatchException If the permission isn't granted.
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public List<UserDTO> getAllUser(){
        List<UserDTO> users = userService.getAllUser();
        return users;
    }

    /**
     * Retrieve the username from the SecurityContextHolder.
     *
     * @return Returns the currently logged in user.
     */
    @GetMapping("/loggedin")
    public UserDTO getLoggedInUser(){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getLoggedInUser(userName);
        return user;
    }

    /**
     * Gets the registered user informations and sets the created user's informations to that.
     *
     * @param user The given user from the registration.
     * @return A UserDTO object with every field the User model has.
     */
    @PostMapping("/")
    public UserDTO postCreateNewUser(@Valid @RequestBody UserDTO user) {
        User createdUser = new User();
        createdUser.setUserName(user.getUserName());
        createdUser.setPassword(user.getPassword());
        createdUser.setEmail(user.getEmail());
        createdUser.setFullName(user.getFullName());
        createdUser.setBirthdate(user.getBirthdate());

        UserDTO createUser = userService.createNewUser(createdUser);
        return createUser;
    }

    /**
     * Gets a LoginDTO object that only has the Username and Password field.
     * Search if there is a registered user with the same Username-Password pair.
     *
     * @param user The given user from the login.
     * @return A response for the succesfull login.
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> postLoginUser(@RequestBody LoginDTO user) {
        System.out.println(user.getPassword() + " " + user.getUserName());
        LoginDTO loggedInUser = userService.loginByUserName(user.getUserName(), user.getPassword());
        String token = jwtUtil.generateToken(loggedInUser.getUserName());
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        return ResponseEntity.ok(response);
    }

    /**
     * Change the role of the user that has that ID.
     *
     * @param id The user's ID.
     * @param role The new role.
     */
    @PatchMapping("/changerole")
    public void patchChangeRole(@RequestParam Long id, @RequestParam String role) {
        userService.changeRole(id, role);
    }

    /**
     * Retrieves the username from the SecurityContextHolder and sets the new password to the currently logged in user.
     *
     * @param password The user's new password.
     */
    @PatchMapping("/newpassword")
    public void patchNewPassword(@RequestParam String password) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.changePassword(userName, password);
    }

    /**
     * Retrieves the username of the currently logged in user form SecurityContextHolder and sets the "isdeleted" value to true;
     *
     */
    @PatchMapping("/deleteme")
    public void deleteLoggedInUser() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        userService.deleteUser(userName);
    }

    /**
     * Retrieves the username of the currently logged in user form SecurityContextHolder and checks if it is an admin.
     * If true then sets the "isdeleted" value to false;
     *
     * @param id The user's ID to be recovered.
     * @throws RoleDoesntMatchException If the permission isn't granted.
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/recover")
    public void recoverUser(@RequestParam Long id) {
        userService.recoverUser(id);
    }
    
}
