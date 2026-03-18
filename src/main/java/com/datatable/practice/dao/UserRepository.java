package com.datatable.practice.dao;

import com.datatable.practice.entities.Role;
import com.datatable.practice.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

//    Optional<User> findByPhoneNumber(String phoneNumber);

//    Optional<User> findByEmail(String email);

//    Optional<User> findByUsernameOrPhoneNumber(String username, String phoneNumber);

    List<User> findByRole(Role role);

    Boolean existsByUsername(String username);

//    Boolean existsByPhoneNumber(String phoneNumber);

//    Boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.role = :role")
    List<User> findActiveUsersByRole(@Param("role") Role role);
}
