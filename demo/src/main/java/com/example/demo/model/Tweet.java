package com.example.demo.model;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;

public class Tweet {
    @Getter
    @Setter
    private Long id;
    @Getter
    @Setter
    private Long userId;
    @Getter
    @Setter
    private String content;
    @Getter
    @Setter
    private LocalDateTime createdAt;

    public Tweet(Long id , Long userId , String content, LocalDateTime createdAt){
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.createdAt = createdAt;
    }

}
