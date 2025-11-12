package com.lll.travelplanner.service.impl;

import com.lll.travelplanner.dto.TravelPlanUpdateDto;
import com.lll.travelplanner.entity.TravelPlan;
import com.lll.travelplanner.repository.TravelPlanRepository;
import com.lll.travelplanner.service.TravelPlanService;
import com.lll.travelplanner.vo.TravelPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TravelPlanServiceImpl implements TravelPlanService {

    @Autowired
    private TravelPlanRepository travelPlanRepository;

    @Override
    public TravelPlan createPlan(Long userId, Long conversationId, String planContent) {
        TravelPlan plan = new TravelPlan();
        plan.setUserId(userId);
        plan.setConversationId(conversationId);
        plan.setPlanContent(planContent);
        return travelPlanRepository.save(plan);
    }

    @Override
    public TravelPlanVo findById(Long planId) {
        TravelPlan travelPlan = travelPlanRepository.findById(planId)
                .orElse(null);
        if (travelPlan != null) {
            TravelPlanVo planContentAsVo = travelPlan.getPlanContentAsVo();
            planContentAsVo.setTimestamp(travelPlan.getCreatedAt());
            planContentAsVo.setPlanId(planId);
            planContentAsVo.setStatus(travelPlan.getStatus());
            return planContentAsVo;
        }
        return null;
    }

    @Override
    public List<TravelPlanVo> findByUserId(Long userId) {
        return travelPlanRepository.findByUserId(userId)
                .stream()
                .map(travelPlan -> {
                    TravelPlanVo vo = travelPlan.getPlanContentAsVo();
                    vo.setPlanId(travelPlan.getPlanId());
                    vo.setTimestamp(travelPlan.getCreatedAt());
                    vo.setStatus(travelPlan.getStatus());
                    return vo;
                }) // 假设该方法返回 TravelPlanVo
                .collect(Collectors.toList());
    }

    @Override
    public TravelPlanVo updatePlan(TravelPlanUpdateDto dto) {
        TravelPlan existing = travelPlanRepository.findById(dto.getId())
                .orElse(null);
        if (existing == null) {
            return null; // 或抛出异常，根据业务需求
        }
        if (dto.getPlanContent() != null) {
            existing.setPlanContent(dto.getPlanContent());
        }
        TravelPlan save = travelPlanRepository.save(existing);
        TravelPlanVo planContentAsVo = save.getPlanContentAsVo();
        planContentAsVo.setPlanId(save.getPlanId());
        planContentAsVo.setStatus(save.getStatus());
        return planContentAsVo;
    }

    @Override
    public void saveById(Long id) {
        TravelPlan travelPlan = travelPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TravelPlan not found with id: " + id));
        travelPlan.setIsSaved(true);
        travelPlanRepository.save(travelPlan);
    }

    @Override
    public List<TravelPlanVo> getSavedByUserId(Long userId) {
        return travelPlanRepository.findByUserIdAndIsSavedTrue(userId)
                .stream()
                .map(travelPlan -> {
                    TravelPlanVo vo = travelPlan.getPlanContentAsVo();
                    vo.setPlanId(travelPlan.getPlanId());
                    vo.setTimestamp(travelPlan.getCreatedAt());
                    vo.setStatus(travelPlan.getStatus());
                    return vo;
                }) // 假设该方法返回 TravelPlanVo
                .collect(Collectors.toList());
    }

    @Override
    public void updateStatus(Long planId, String status) {
        TravelPlan travelPlan = travelPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("TravelPlan not found with id: " + planId));
        travelPlan.setStatus(status);
        travelPlanRepository.save(travelPlan);
    }

    @Override
    public boolean deleteById(Long id) {
        if (!travelPlanRepository.existsById(id)) {
            return false;
        }
        Optional<TravelPlan> byId = travelPlanRepository.findById(id);
        if(byId.isPresent()){
            TravelPlan travelPlan = byId.get();
            travelPlan.setIsSaved(false);
            travelPlanRepository.save(travelPlan);
        }
        return true;
    }
}