package com.example.demo.service;

import com.example.demo.model.Tweet;
import com.example.demo.model.User;
import com.example.demo.repository.TweetRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TweetService {

    private final TweetRepository tweetRepo;
    private final UserRepository userRepo;

    public TweetService(TweetRepository tweetRepo, UserRepository userRepo) {
        this.tweetRepo = tweetRepo;
        this.userRepo = userRepo;
    }

    public Tweet createTweet(Long userId, Tweet tweet) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + userId));
        tweet.setUser(user);
        return tweetRepo.save(tweet);
    }

    public List<Tweet> getAllTweets() {
        return tweetRepo.findAll();
    }

    public Tweet getTweetById(Long tweetId) {
        return tweetRepo.findById(tweetId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tweet not found with id: " + tweetId));
    }

    public List<Tweet> getTweetsByUser(Long userId) {
        if (!userRepo.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + userId);
        }
        return tweetRepo.findByUserId(userId);
    }

    public void deleteTweet(Long tweetId) {
        if (!tweetRepo.existsById(tweetId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tweet not found with id: " + tweetId);
        }
        tweetRepo.deleteById(tweetId);
    }
}