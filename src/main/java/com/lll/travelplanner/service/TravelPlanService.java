package com.lll.travelplanner.service;

import com.lll.travelplanner.dto.TravelPlanUpdateDto;
import com.lll.travelplanner.entity.TravelPlan;
import com.lll.travelplanner.vo.TravelPlanVo;

import java.util.List;

public interface TravelPlanService {
    

    TravelPlan createPlan(Long userId, Long conversationId, String planContent);

    TravelPlanVo findById(Long planId);

    List<TravelPlanVo> findByUserId(Long userId);

    boolean deleteById(Long id);

    TravelPlanVo updatePlan(TravelPlanUpdateDto dto);

    void saveById(Long id);

    List<TravelPlanVo> getSavedByUserId(Long userId);

    void updateStatus(Long planId, String status);
}
