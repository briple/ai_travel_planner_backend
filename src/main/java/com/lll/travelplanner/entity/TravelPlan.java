package com.lll.travelplanner.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lll.travelplanner.vo.TravelPlanVo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "travel_plan", indexes = {
        @Index(name = "idx_travel_plan_user_id", columnList = "user_id")
})
@Data
@NoArgsConstructor
public class TravelPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 或 GenerationType.IDENTITY（若用 Long）
    @Column(name = "plan_id", updatable = false, nullable = false)
    private Long planId;

    @Column(name="user_id", nullable = false)
    private Long userId;

    @Column(name = "conversation_id", nullable = false)
    private Long conversationId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "plan_content", columnDefinition = "json", nullable = false)
    private String planContent; // 存储完整的 JSON 字符串（即你定义的 TravelPlan 结构）

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "is_saved", nullable = false)
    private Boolean isSaved = false;

    @Column(name = "status", nullable = true)
    private String status; // planning / ongoing / completed / cancelled

    // --- 生命周期回调 ---
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public void setPlanContentFromVo(TravelPlanVo planVo) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            this.planContent = mapper.writeValueAsString(planVo);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize TravelPlanVo to JSON", e);
        }
    }

    // --- 辅助方法：从 planContent 反序列化为指定类型（如 TravelPlan.class）---
    public TravelPlanVo getPlanContentAsVo() {
        if (this.planContent == null || this.planContent.isEmpty()) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(this.planContent, TravelPlanVo.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize JSON to TravelPlanVo", e);
        }
    }
}
