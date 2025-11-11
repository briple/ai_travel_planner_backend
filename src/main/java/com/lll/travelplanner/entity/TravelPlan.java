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
@Table(name = "travel_plan")
@Data
@NoArgsConstructor
public class TravelPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // 或 GenerationType.IDENTITY（若用 Long）
    @Column(name = "plan_id", updatable = false, nullable = false)
    private String planId; // 使用 UUID 字符串作为主键

    @Column(name = "destination", nullable = false)
    private String destination;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "budget")
    private Integer budget;

    @Column(name = "person")
    private Integer person;

    @Column(name = "preferences")
    private String preferences;

    @Column(name = "departure_date")
    private String departureDate;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "plan_content", columnDefinition = "json", nullable = false)
    private String planContent; // 存储完整的 JSON 字符串（即你定义的 TravelPlan 结构）

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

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
