package com.lll.travelplanner.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", unique = true, nullable = false)
    private String userId;

    @Column(name = "username", unique = true, nullable = false, length = 50)
    private String username;

    @Column(name = "phone", unique = true, length = 20)
    private String phone;

    @Column(name="password")
    private String password;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // 构造函数
    public User() {
        this.createdAt = LocalDateTime.now();
    }

    public User(String userId, String username, String phoneNumber) {
        this();
        this.userId = userId;
        this.username = username;
        this.phone = phoneNumber;
    }
}
