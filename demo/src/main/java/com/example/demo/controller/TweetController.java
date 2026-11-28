package com.example.demo.controller;

import com.example.demo.model.Tweet;
import com.example.demo.service.TweetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TweetController {

    private final TweetService tweetService;

    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    @PostMapping("/users/{userId}/tweets")
    public ResponseEntity<Tweet> createTweet(@PathVariable Long userId, @RequestBody Tweet tweet) {
        Tweet created = tweetService.createTweet(userId, tweet);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/tweets")
    public List<Tweet> getAllTweets() {
        return tweetService.getAllTweets();
    }

    @GetMapping("/tweets/{tweetId}")
    public Tweet getTweetById(@PathVariable Long tweetId) {
        return tweetService.getTweetById(tweetId);
    }

    @GetMapping("/users/{userId}/tweets")
    public List<Tweet> getTweetsByUser(@PathVariable Long userId) {
        return tweetService.getTweetsByUser(userId);
    }

    @DeleteMapping("/tweets/{tweetId}")
    public ResponseEntity<Void> deleteTweet(@PathVariable Long tweetId) {
        tweetService.deleteTweet(tweetId);
        return ResponseEntity.noContent().build();
    }
}