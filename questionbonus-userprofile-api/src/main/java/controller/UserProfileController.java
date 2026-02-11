package com.example.questionbonus_userprofile_api.controller;

import com.example.questionbonus_userprofile_api.model.UserProfile;
import com.example.questionbonus_userprofile_api.response.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private List<UserProfile> users = new ArrayList<>();

    // Sample data
    public UserProfileController() {
        users.add(new UserProfile(1L, "john_doe",
                "john@example.com", "John Doe",
                25, "USA", "Java Developer", true));

        users.add(new UserProfile(2L, "alice",
                "alice@gmail.com", "Alice Smith",
                30, "Canada", "Designer", false));
    }

    //  CREATE
    @PostMapping
    public ApiResponse<UserProfile> createUser(@RequestBody UserProfile user) {
        users.add(user);
        return new ApiResponse<>(true,
                "User profile created successfully", user);
    }

    //  READ ALL
    @GetMapping
    public ApiResponse<List<UserProfile>> getAllUsers() {
        return new ApiResponse<>(true,
                "Users retrieved successfully", users);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ApiResponse<UserProfile> getUserById(@PathVariable Long id) {

        for (UserProfile user : users) {
            if (user.getUserId().equals(id)) {
                return new ApiResponse<>(true,
                        "User found", user);
            }
        }

        return new ApiResponse<>(false,
                "User not found", null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ApiResponse<UserProfile> updateUser(
            @PathVariable Long id,
            @RequestBody UserProfile updatedUser) {

        for (UserProfile user : users) {
            if (user.getUserId().equals(id)) {

                user.setUsername(updatedUser.getUsername());
                user.setEmail(updatedUser.getEmail());
                user.setFullName(updatedUser.getFullName());
                user.setAge(updatedUser.getAge());
                user.setCountry(updatedUser.getCountry());
                user.setBio(updatedUser.getBio());
                user.setActive(updatedUser.isActive());

                return new ApiResponse<>(true,
                        "User updated successfully", user);
            }
        }

        return new ApiResponse<>(false,
                "User not found", null);
    }

    //  DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {

        users.removeIf(u -> u.getUserId().equals(id));

        return new ApiResponse<>(true,
                "User deleted successfully", null);
    }

    //  SEARCH BY USERNAME
    @GetMapping("/search/username/{username}")
    public ApiResponse<List<UserProfile>> searchByUsername(
            @PathVariable String username) {

        List<UserProfile> result = users.stream()
                .filter(u -> u.getUsername()
                        .equalsIgnoreCase(username))
                .collect(Collectors.toList());

        return new ApiResponse<>(true,
                "Search results", result);
    }

    //  SEARCH BY COUNTRY
    @GetMapping("/search/country/{country}")
    public ApiResponse<List<UserProfile>> searchByCountry(
            @PathVariable String country) {

        List<UserProfile> result = users.stream()
                .filter(u -> u.getCountry()
                        .equalsIgnoreCase(country))
                .collect(Collectors.toList());

        return new ApiResponse<>(true,
                "Search results", result);
    }

    //  SEARCH BY AGE RANGE
    @GetMapping("/search/age")
    public ApiResponse<List<UserProfile>> searchByAgeRange(
            @RequestParam int min,
            @RequestParam int max) {

        List<UserProfile> result = users.stream()
                .filter(u -> u.getAge() >= min && u.getAge() <= max)
                .collect(Collectors.toList());

        return new ApiResponse<>(true,
                "Search results", result);
    }

    //  ACTIVATE USER
    @PatchMapping("/{id}/activate")
    public ApiResponse<UserProfile> activateUser(
            @PathVariable Long id) {

        for (UserProfile user : users) {
            if (user.getUserId().equals(id)) {
                user.setActive(true);
                return new ApiResponse<>(true,
                        "User activated", user);
            }
        }

        return new ApiResponse<>(false,
                "User not found", null);
    }

    //  DEACTIVATE USER
    @PatchMapping("/{id}/deactivate")
    public ApiResponse<UserProfile> deactivateUser(
            @PathVariable Long id) {

        for (UserProfile user : users) {
            if (user.getUserId().equals(id)) {
                user.setActive(false);
                return new ApiResponse<>(true,
                        "User deactivated", user);
            }
        }

        return new ApiResponse<>(false,
                "User not found", null);
    }
}
