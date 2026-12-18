package com.joshua.springlearning.services;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import com.joshua.springlearning.dtos.requests.CreateUserRequest;
import com.joshua.springlearning.exceptions.UserNotFoundException;
import com.joshua.springlearning.models.User;


@Service
public class UserService {

  private final List<User> users = new ArrayList<>();
  private Long nextId = 1L;

  public UserService() {}

  // get all users
  public List<User> getAllUsers() {
    return users;
  }

  // create/add a user and return it
  public User createUser(CreateUserRequest request) {
    User user = new User(
      nextId,
      request.getFirstName(),
      request.getLastName(),
      request.getOtherName(),
      request.getEmail(),
      request.getPassword(),
      LocalDateTime.now()
    );
    users.add(user);
    nextId++;

    return user;
  }

  // get a user by email
  public User getUserByEmail(String email) {
    for(User user : users) {
      if (user.getEmail().equals(email)) {
        return user;
      }
    }

    throw new UserNotFoundException("User with email " + email + " was not found!");
  }
}
