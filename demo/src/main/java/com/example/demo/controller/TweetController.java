package com.example.demo.controller;

import com.example.demo.model.Tweet;
import com.example.demo.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/user/{userID}/tweet")
public class TweetController {
    private List<Tweet> tweets = new ArrayList<>();

    @PostMapping
    public Tweet addTweet(@RequestBody Tweet tweet) {
        tweets.add(tweet);
        return tweet;
    }

    @GetMapping
    public List<Tweet> getTweets() {
        return tweets;
    }

    @GetMapping("/{id}")
    public Tweet getTweets(@PathVariable Long id) {
        return tweets.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        tweets.removeIf(s -> s.getId().equals(id));
        return "User deleted!";
    }
}
