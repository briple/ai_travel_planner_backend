package com.lll.travelplanner.controller;
import com.lll.travelplanner.dto.GeneratePlanParamDto;
import com.lll.travelplanner.service.GeneratePlanService;
import com.lll.travelplanner.util.MyResponse;
import com.lll.travelplanner.vo.TravelPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/generate")
public class GeneratePlanController {

    @Autowired
    GeneratePlanService generatePlanService;

    @GetMapping("/start")
    public MyResponse generatePlan( @RequestParam String input, @RequestParam Long conversationId, @RequestParam Long userId) {
        TravelPlanVo travelPlanVo = generatePlanService.generatePlan( input, conversationId, userId);
        return MyResponse.success("旅行计划生成成功", travelPlanVo);
    }

    @GetMapping("/continue")
    public MyResponse continueGeneratePlan( @RequestParam String input, @RequestParam Long conversationId, @RequestParam Long userId) {
        TravelPlanVo travelPlanVo = generatePlanService.continueGeneratePlan( input, conversationId, userId);
        return MyResponse.success("旅行计划生成成功", travelPlanVo);
    }



}
