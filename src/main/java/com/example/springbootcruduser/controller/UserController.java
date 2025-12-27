package com.example.springbootcruduser.controller;

import com.example.springbootcruduser.dto.UserDto;
import com.example.springbootcruduser.entity.User;
import com.example.springbootcruduser.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Constructor injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * CREATE – Save multiple users
     */
    @PostMapping
    public List<User> createUsers(@RequestBody List<UserDto> dtoList) {
        return userService.createUsers(dtoList);
    }

    /**
     * READ – Get user by ID
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    /**
     * READ – Get all users
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * UPDATE – Update user by ID
     */
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody UserDto dto) {

        return userService.updateUser(id, dto);
    }

    /**
     * DELETE – Delete user by ID
     */
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}