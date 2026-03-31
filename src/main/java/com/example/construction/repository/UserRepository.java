package com.example.construction.repository;

import com.example.construction.model.Role;
import com.example.construction.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsernameAndPassword(String username, String password);
    List<User> findByRoleIn(List<Role> roles);
}
