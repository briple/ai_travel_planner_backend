package com.lll.travelplanner.service;

import com.lll.travelplanner.vo.TravelPlanVo;

public interface GeneratePlanService {
    TravelPlanVo generatePlan(String input, Long conversationId, Long userId);

    TravelPlanVo continueGeneratePlan(String input, Long conversationId, Long userId);
}
