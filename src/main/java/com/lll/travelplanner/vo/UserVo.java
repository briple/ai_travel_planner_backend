package com.lll.travelplanner.vo;

import jakarta.persistence.Column;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@Data
public class UserVo {
    private Long userId;
    private String username;
    private String phone;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
}
