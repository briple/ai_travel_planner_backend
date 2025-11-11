package com.lll.travelplanner.service;

import com.lll.travelplanner.dto.GeneratePlanParamDto;
import com.lll.travelplanner.vo.TravelPlanVo;

public interface GeneratePlanService {
    TravelPlanVo generatePlan(GeneratePlanParamDto generatePlanParamDto, String input, Long conversationId, Long userId);
}
