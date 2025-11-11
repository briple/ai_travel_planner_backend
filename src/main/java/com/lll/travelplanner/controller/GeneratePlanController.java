package com.lll.travelplanner.controller;

import com.lll.travelplanner.config.DoubaoConfig;
import com.lll.travelplanner.dto.GeneratePlanParamDto;
import com.lll.travelplanner.dto.RegisterDto;
import com.lll.travelplanner.service.GeneratePlanService;
import com.lll.travelplanner.util.MyResponse;
import com.lll.travelplanner.vo.TravelPlanVo;
import com.lll.travelplanner.vo.UserVo;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/generatePlan")
public class GeneratePlanController {

    @Autowired
    GeneratePlanService generatePlanService;

    @PostMapping("/start")
    public MyResponse generatePlan(@RequestBody GeneratePlanParamDto generatePlanParamDto, @RequestParam String input){
        TravelPlanVo travelPlanVo = generatePlanService.generatePlan(generatePlanParamDto, input);
        return MyResponse.success("旅行计划生成成果", travelPlanVo);
    }



}
