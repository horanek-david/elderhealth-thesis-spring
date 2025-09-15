package com.thesis.elderhealth.models;

import java.time.LocalDate;

import com.thesis.elderhealth.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", unique = true)
    private String userName;

    private String password;

    @Column(unique = true)
    private String email;

    @Column(name = "full_name")
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role; 

    @Column(name = "birthdate")
    private LocalDate birthdate;

    @Column(name = "isdeleted", columnDefinition = "TINYINT(1)")
    private boolean isdeleted;

    public User(){

    }

    public User(Long id, String userName, String password, String email, String fullName, Role role, LocalDate birthdate){
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.birthdate = birthdate;
    }

    public User(Long id, String userName, String password, String email, String fullName, Role role, LocalDate birthdate, boolean isdeleted){
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.birthdate = birthdate;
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

    public void setIsDeleted(boolean isdeleted){
        this.isdeleted = isdeleted;
    }

    public boolean getIsDeleted(){
        return this.isdeleted;
    }

}
