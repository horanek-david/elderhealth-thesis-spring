package com.thesis.elderhealth.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user")
public class User {
    @Id
    private Long id;
    private String user_name;
    private String password;
    private String email;
    private String full_name;

    public User(){

    }

    public User(Long id, String user_name, String password, String email, String full_name){
        this.id = id;
        this.user_name = user_name;
        this.password = password;
        this.email = email;
        this.full_name = full_name;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public void setUserName(String user_name){
        this.user_name = user_name;
    }

    public String getUserName(){
        return this.user_name;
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

    public void setFullName(String full_name){
        this.full_name = full_name;
    }

    public String getFullName(){
        return this.full_name;
    }

}
