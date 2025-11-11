package com.lll.travelplanner.dto;


import lombok.Data;

@Data
public class TravelPlanUpdateDto {
    private Long id;                // 必填：要更新的计划 ID
    private String planContent;     // 必填：新的计划内容（JSON 字符串）
}
