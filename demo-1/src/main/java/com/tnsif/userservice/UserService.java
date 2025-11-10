package com.tnsif.userservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // Get all users
    public List<User> listAll() {
        return repo.findAll();
    }

    // Save a new user
    public void save(User user) {
        repo.save(user);
    }

    // Get user by ID
    public User get(long id) {
        return repo.findById(id).orElse(null);
    }

    // Delete user by ID
    public void delete(long id) {
        repo.deleteById(id);
    }

    // Update an existing user
    public void update(User user) {
        repo.save(user);
    }
}