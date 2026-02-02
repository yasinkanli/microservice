package com.yasinkanli.microservice;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/users")
public class UserController{

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping(value = "/{productId}", produces= MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<UserResponse> getProduct(@PathVariable Long userId) throws Exception{
    Optional<UserResponse> user = userService.getUserById(userId);
    return user.map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping
  public List<UserResponse> getAllProducts() {
    return userService.getAllUsers();
  }

}