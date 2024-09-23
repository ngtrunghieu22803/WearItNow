package com.wearltnow.controller;

import com.wearltnow.dto.request.UserCreationRequest;
import com.wearltnow.dto.request.UserUpdateRequest;
import com.wearltnow.dto.response.ApiResponse;
import com.wearltnow.dto.response.UserResponse;
import com.wearltnow.model.User;
import com.wearltnow.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;

    @PostMapping("/users")
     ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request) {
        ApiResponse<User> apiResponse = new ApiResponse<>();
        apiResponse.setResult(userService.createUser(request));
        return apiResponse;
    }

    @GetMapping("/users")
    List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    UserResponse getUser(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/users/{id}")
    UserResponse updateUser(@RequestBody UserUpdateRequest request, @PathVariable("id") Long id) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/users/{id}")
    String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return "User deleted";
    }
}
