package com.frode.frodeuserapi.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    public List<String> getAllUsers() {
        return List.of("user1", "user2", "user3");
    }

    public String addUser(String name) {
        return "user added";
    }
}
