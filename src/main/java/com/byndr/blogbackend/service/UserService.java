package com.byndr.blogbackend.service;

import com.byndr.blogbackend.controller.request.UserRequest;
import com.byndr.blogbackend.entity.User;
import com.byndr.blogbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(UserRequest request) {

        userRepository.findByEmail(request.getEmail())
                .ifPresent(user -> {
                    throw new RuntimeException("User already exists");
                });

        String token = UUID.randomUUID().toString();
        User user = User.builder()
                .email(request.getEmail())
                .name(request.getName())
                .startDate(request.getStartDate() != null ? request.getStartDate() : LocalDate.now())
                .token(token)
                .active(true)
                .build();

        return userRepository.save(user);
    }
}
