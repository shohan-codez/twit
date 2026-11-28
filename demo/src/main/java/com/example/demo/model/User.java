package com.example.demo.model;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class User {
    private Long id;
    private String fullName;
    private String password;
    private String username;
    private String email;

    public User(Long id, String fullName,String username, String email,String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
    }


}