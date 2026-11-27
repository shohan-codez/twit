package com.example.demo.model;

import lombok.Getter;
import lombok.Setter;

public class User {
    @Getter
    @Setter
    private Long id;
    @Getter
    @Setter
    private String fullName;
    @Getter
    @Setter
    private String password;
    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String email;

    public User(Long id, String fullName,String username, String email,String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
    }


}