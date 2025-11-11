package com.lll.travelplanner.controller;
import com.lll.travelplanner.dto.GeneratePlanParamDto;
import com.lll.travelplanner.service.GeneratePlanService;
import com.lll.travelplanner.util.MyResponse;
import com.lll.travelplanner.vo.TravelPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/generatePlan")
public class GeneratePlanController {

    @Autowired
    GeneratePlanService generatePlanService;

    @PostMapping("/start")
    public MyResponse generatePlan(@RequestBody GeneratePlanParamDto generatePlanParamDto, @RequestParam String input, @RequestParam Long conversationId, Long userId) {
        TravelPlanVo travelPlanVo = generatePlanService.generatePlan(generatePlanParamDto, input, conversationId, userId);
        return MyResponse.success("旅行计划生成成果", travelPlanVo);
    }



}
