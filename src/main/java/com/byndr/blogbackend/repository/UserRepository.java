package com.byndr.blogbackend.repository;

import com.byndr.blogbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    List<User> findAllByActiveTrue();

    Optional<User> findByToken(String token);
}
