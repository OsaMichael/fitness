package com.fitness.userservice.service;


import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j // for logs
public class UserService {

    @Autowired
    private UserRepository repository;

    //public UserService(UserRepository repository) {
     //   this.repository = repository;
   // }

    public UserResponse register(@Valid RegisterRequest request) {

         if (repository.existsByEmail(request.getEmail())) {
             throw new RuntimeException("Email already exists");
         }

         User user = new User();
         user.setFirstName(request.getFirstName());
         user.setLastName(request.getLastName());
         user.setPassword(request.getPassword());
         user.setEmail(request.getEmail());
         
    User saveUser =  repository.save(user);
    UserResponse userResponse = new UserResponse();
    userResponse.setId(saveUser.getId());
    userResponse.setFirstName(saveUser.getFirstName());
    userResponse.setLastName(saveUser.getLastName());
    userResponse.setEmail(saveUser.getEmail());
    userResponse.setPassword(saveUser.getPassword());
    userResponse.setCreatedAt(saveUser.getCreatedAt());
    userResponse.setUpdatedAt(saveUser.getUpdatedAt());
    return userResponse;
    }

    public UserResponse getUserProfile(String userId) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPassword(user.getPassword());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());
        return userResponse;
    }

    public Boolean existByUserId(String userId) {
        log.info("Calling User Validation API for userId: {}", userId);
        return repository.existsById(userId);
    }
}
