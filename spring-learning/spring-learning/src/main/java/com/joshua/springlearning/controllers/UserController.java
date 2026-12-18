package com.joshua.springlearning.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.joshua.springlearning.dtos.requests.CreateUserRequest;
import com.joshua.springlearning.models.User;
import com.joshua.springlearning.services.UserService;
import jakarta.validation.Valid;



@RestController
public class UserController {
  
  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  // get all users
  @GetMapping("/users")
  public List<User> getAllUsers() {
    return userService.getAllUsers();
  }

  // create a user
  @PostMapping("/users/register")
  public User createUser(@Valid @RequestBody CreateUserRequest request) {
    return userService.createUser(request);
  }
  
}
