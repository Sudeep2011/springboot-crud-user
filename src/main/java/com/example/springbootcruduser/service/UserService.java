package com.example.springbootcruduser.service;

import com.example.springbootcruduser.dto.UserDto;
import com.example.springbootcruduser.entity.User;
import com.example.springbootcruduser.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Constructor Injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * CREATE (Multiple Users)
     * DTO -> Entity (using constructor) -> saveAll
     */
    public List<User> createUsers(List<UserDto> dtoList) {

        List<User> users = new ArrayList<>();

        for (UserDto dto : dtoList) {

            User user = new User(
                    null,                    // id = null (DB will auto-generate)
                    dto.getName(),            // name
                    dto.getEmail(),           // email
                    dto.getMobileNumber()     // mobile number
            );

            users.add(user);
        }

        return userRepository.saveAll(users);
    }

    /**
     * READ user by ID
     */
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    /**
     * READ all users
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * UPDATE user (constructor-based)
     */
    public User updateUser(Long id, UserDto dto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        User updatedUser = new User(
                existingUser.getId(),   // same id (important for update)
                dto.getName(),
                dto.getEmail(),
                dto.getMobileNumber()
        );

        return userRepository.save(updatedUser);
    }

    /**
     * DELETE user by ID
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}