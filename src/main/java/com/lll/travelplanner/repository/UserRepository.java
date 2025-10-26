package com.lll.travelplanner.repository;

import com.lll.travelplanner.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String userName);

    boolean existsByPhoneNumber(String phone);

    Optional<User> findByPhoneNumber(String phone);
}
