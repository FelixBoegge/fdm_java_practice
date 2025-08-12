package com.fdmgroup.userapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.userapi.model.User;
import com.fdmgroup.userapi.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User createUser(User user) {
        User existingUser = userRepo.findByUsername(user.getUsername());

        if(existingUser == null) {
            return userRepo.save(user);
        }
        return null;
    }

    public User getUserById(int userId) {
        Optional<User> userFound = userRepo.findById(userId);
        if(userFound.isPresent()) {
            return userFound.get();
        }
        return null;
    }

    public boolean updateUser(User user) {
        if(userRepo.existsById(user.getId())) {
            userRepo.save(user);
            return true;
        }
        return false;
    }

    public boolean removeUser(int userId) {
        if(userRepo.existsById(userId)) {
            userRepo.deleteById(userId);
            return true;
        }
        return false;
    }

    public User getUserByUsername(String username) {
        return userRepo.findByUsername(username);
    }
}
