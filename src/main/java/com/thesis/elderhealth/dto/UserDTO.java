package com.thesis.elderhealth.dto;

import java.time.LocalDate;

import com.thesis.elderhealth.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public class UserDTO {
    private Long id;

    private String userName;

    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=.])(?=\\S+$).{8,20}$", 
            message = "Required: A small letter, a capital letter, a number and a special charachter and between 8 and 20 character!")
    private String password;
    
    @Email(message = "Please, give a valid email formation!")
    private String email;
    
    private String fullName;

    private Role role;

    private LocalDate birthdate;

    private boolean isdeleted;

    public UserDTO(){

    }

    public UserDTO(Long id, String userName, String password, String email, String fullName, LocalDate birthdate, Role role){
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.birthdate = birthdate;
        this.role = role;
    }

    public UserDTO(Long id, String userName, String password, String email, String fullName, Role role, LocalDate birthdate, boolean isdeleted){
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.birthdate = birthdate;
        this.role = role;
        this.isdeleted = isdeleted;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public void setUserName(String userName){
        this.userName = userName;
    }

    public String getUserName(){
        return this.userName;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getPassword(){
        return this.password;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getFullName(){
        return this.fullName;
    }

    public void setRole(Role role){
        this.role = role;
    }

    public Role getRole(){
        return this.role;
    }

    public void setBirthdate(LocalDate birthdate){
        this.birthdate = birthdate;
    }

    public LocalDate getBirthdate(){
        return this.birthdate;
    }

    public void setIsDelted(boolean isdeleted){
        this.isdeleted = isdeleted;
    }

    public boolean getIsDeleted(){
        return this.isdeleted;
    }
}
