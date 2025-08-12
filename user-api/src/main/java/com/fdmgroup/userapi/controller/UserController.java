package com.fdmgroup.userapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.userapi.model.User;
import com.fdmgroup.userapi.service.UserService;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin(origins="http://localhost:3000")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);

        if (createdUser != null) {
            URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{userId}")
                .buildAndExpand(createdUser.getId())
                .toUri();
            return ResponseEntity
                .created(location)
                .build();
        }
        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .build();
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);

        if(user != null) {
            return ResponseEntity
                .status(HttpStatus.OK)
                .body(user);
        }
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .build();
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user) {
        if(userService.updateUser(user)) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAcademy(@PathVariable int id) {
        if(userService.removeUser(id)) {
            return ResponseEntity
                .status(HttpStatus.OK)
                .build();
        }
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .build();
    }

    

    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUserame(@PathVariable("username") String username) {
        User user = userService.getUserByUsername(username);

        if(user != null) {
            return ResponseEntity
                .status(HttpStatus.OK)
                .body(user);
        }

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .build();
    }




}
