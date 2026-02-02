package com.yasinkanli.microservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {


  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }


  public List<UserResponse> getAllUsers() {
    var userEntities = userRepository.findAll();
    return userEntities.stream().map(this::toResponse).toList();
  }

  //mapper function
  private UserResponse toResponse(UserEntity e) {
    return new UserResponse(
      e.getUsername(),
      e.getEmail(),
      e.getFirstName(),
      e.getLastName()
    );
  }

  public Optional<UserResponse> getUserById(Long id) {
    return userRepository.findById(id).map(this::toResponse);
  }

}
