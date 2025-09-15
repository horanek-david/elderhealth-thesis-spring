package com.thesis.elderhealth.dto;

public class LoginDTO {
    private String userName;
    private String password;

    public LoginDTO(){

    }

    public LoginDTO(String userName, String password){
        this.userName = userName;
        this.password = password;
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
}
