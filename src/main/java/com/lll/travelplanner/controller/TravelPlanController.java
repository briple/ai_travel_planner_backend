package com.lll.travelplanner.controller;

import com.lll.travelplanner.dto.TravelPlanUpdateDto;
import com.lll.travelplanner.entity.TravelPlan;
import com.lll.travelplanner.service.TravelPlanService;
import com.lll.travelplanner.util.MyResponse;
import com.lll.travelplanner.vo.TravelPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plan")
public class TravelPlanController {

    @Autowired
    private TravelPlanService travelPlanService;

    /**
     * 创建旅行计划
     */
    @PostMapping("/create")
    public MyResponse createTravelPlan(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long conversationId,
            @RequestParam String planContent) {
        TravelPlan saved = travelPlanService.createPlan(userId, conversationId, planContent);
        return MyResponse.success("旅行计划创建成功", saved.getPlanContentAsVo());
    }

    /**
     * 根据 ID 获取旅行计划
     */
    @GetMapping("/get")
    public MyResponse getTravelPlanById(@RequestParam Long planId) {
        TravelPlanVo plan = travelPlanService.findById(planId);
        return MyResponse.success("查询成功", plan);
    }

    /**
     * 根据用户 ID 查询所有旅行计划
     */
    @GetMapping("/listByUser")
    public MyResponse getPlansByUserId(@RequestParam Long userId) {
        List<TravelPlanVo> plans = travelPlanService.findByUserId(userId);
        return MyResponse.success("查询成功", plans);
    }

    /**
     * 更新旅行计划（通过 ID + 新内容）
     */
    @PostMapping("/update")
    public MyResponse updateTravelPlan(@RequestBody TravelPlanUpdateDto dto) {
        TravelPlanVo updated = travelPlanService.updatePlan(dto);
        return MyResponse.success("旅行计划更新成功", updated);
    }

    /**
     * 删除旅行计划
     */
    @PostMapping("/delete") // 用 POST 避免 DELETE 被浏览器限制
    public MyResponse deleteTravelPlan(@RequestParam Long id) {
        boolean deleted = travelPlanService.deleteById(id);
        return MyResponse.success("旅行计划删除成功", deleted);
    }

    @PostMapping("/save") // 用 POST 避免 DELETE 被浏览器限制
    public MyResponse saveTravelPlan(@RequestParam Long id) {
        travelPlanService.saveById(id);
        return MyResponse.success("旅行计划保存成功", null);
    }


    @GetMapping("/getSaved") // 用 POST 避免 DELETE 被浏览器限制
    public MyResponse getSavedTravelPlan(@RequestParam Long userId) {
        List<TravelPlanVo> list = travelPlanService.getSavedByUserId(userId);
        return MyResponse.success("保存的计划获取成功", list);
    }
}