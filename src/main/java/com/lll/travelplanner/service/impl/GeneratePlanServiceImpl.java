package com.lll.travelplanner.service.impl;

import com.lll.travelplanner.config.DoubaoConfig;
import com.lll.travelplanner.entity.TravelPlan;
import com.lll.travelplanner.repository.TravelPlanRepository;
import com.lll.travelplanner.service.ConversationService;
import com.lll.travelplanner.service.GeneratePlanService;
import com.lll.travelplanner.vo.TravelPlanVo;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class GeneratePlanServiceImpl implements GeneratePlanService {

    @Autowired
    DoubaoConfig doubaoConfig;

    @Autowired
    TravelPlanRepository travelPlanRepository;


    @Autowired
    ConversationService conversationService;

    @Transactional
    @Override
    public TravelPlanVo generatePlan(String input, Long conversationId, Long userId) {
        System.out.println("开始生产对话");
        ChatMessage chatMessage = ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(prompt.replace("{input}", input))
                .build();
        ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                .model(doubaoConfig.getEndpointId())
                .messages(java.util.List.of(chatMessage))
                .maxTokens(16384)  // 增大到 tokens
                .build();

        String response = (String) doubaoConfig.arkService()
                .createChatCompletion(chatCompletionRequest)
                .getChoices().get(0).getMessage().getContent();
        System.out.println("AI Response: " + response);
        // === 5. 保存行程计划到 travel_plan 表（可选）===
        TravelPlan travelPlan = new TravelPlan();
        travelPlan.setPlanContent(response);
        travelPlan.setConversationId(conversationId);
        travelPlan.setUserId(userId);
        travelPlan.setStatus("planning");
        travelPlan.setPlanContent(response);
        TravelPlan save = travelPlanRepository.save(travelPlan);
        if (conversationId != null) {
            conversationService.saveMessage(conversationId, "user", input , null);
            conversationService.saveMessage(conversationId, "assistant", response, save.getPlanId());
        }
        conversationService.updateConversationTitle(conversationId, input);
        return travelPlan.getPlanContentAsVo();
    }

    @Transactional
    @Override
    public TravelPlanVo continueGeneratePlan(String input, Long conversationId, Long userId) {
        List<com.lll.travelplanner.entity.ChatMessage> historyEntities = conversationService.getMessagesByConversationId(conversationId);
        List<ChatMessage> messages = new ArrayList<>();
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.SYSTEM)
                .content(prompt)
                .build());
        for (com.lll.travelplanner.entity.ChatMessage entity : historyEntities) {
            ChatMessageRole role = "user".equals(entity.getRole()) ?
                    ChatMessageRole.USER :
                    ChatMessageRole.ASSISTANT;
            messages.add(ChatMessage.builder()
                    .role(role)
                    .content(entity.getMessage())
                    .build());
        }

        // 3. 添加用户最新输入
        messages.add(ChatMessage.builder()
                .role(ChatMessageRole.USER)
                .content(input == null ? "" : input.trim())
                .build());

        // 4. 调用大模型
        ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                .model(doubaoConfig.getEndpointId())
                .maxTokens(16384)  // 增大到 tokens
                .messages(messages)
                .build();

        String response = (String) doubaoConfig.arkService()
                .createChatCompletion(chatCompletionRequest)
                .getChoices().get(0).getMessage().getContent();

        System.out.println("AI Modified Response: " + response);
        // 6. 保存新的 TravelPlan（每次修改都新建一条记录，便于追溯）
        TravelPlan travelPlan = new TravelPlan();
        travelPlan.setPlanContent(response);
        travelPlan.setConversationId(conversationId);
        travelPlan.setUserId(userId);
        travelPlan.setStatus("planning");
        travelPlan = travelPlanRepository.save(travelPlan);
        // 5. 保存新消息到对话
        conversationService.saveMessage(conversationId, "user",  input, null);
        conversationService.saveMessage(conversationId, "assistant", response, travelPlan.getPlanId());
        return travelPlan.getPlanContentAsVo();
    }


    private static final String prompt = "你是一位专业的AI旅行规划师。请根据用户提供的旅行参数，生成一份详细、可行、本地化且考虑实时天气因素的旅行计划，一天的行程距离最好较为紧密。请分析input中的内容，若没要求则自行规定,保证回答完整且字数不要超过最大token\n" +
            "\n" +
            "- 用户要求：{input}\n" +
            "\n" +
            "【任务要求】\n" +
            "1. 行程必须按天划分（第1天、第2天……第N天），每一天从早上到晚上安排完整。\n" +
            "2. 每天的安排必须包含以下四类内容，并按时间顺序排列：\n" +
            "   - 餐饮（早餐、午餐、晚餐）\n" +
            "   - 游览/体验（景点、文化、购物等）\n" +
            "   - 住宿（仅第1晚起标注，需含酒店名称或区域）\n" +
            "   - 交通（相邻活动之间的移动方式）\n" +
            "3. 每个活动项必须包含以下字段：\n" +
            "   - time: \"HH:mm\"（24小时制）\n" +
            "   - title: 活动简短标题（如\"浅草寺参观\"）\n" +
            "   - location: 详细地点名称（需可被地图识别，如\"日本东京都台东区浅草2-3-1\"）\n" +
            "   - latitude: 纬度坐标（精确到小数点后6位）\n" +
            "   - longitude: 经度坐标（精确到小数点后6位）\n" +
            "   - desc: 50字以内描述\n" +
            "   - type: 枚举值 [\"餐饮\", \"景点\", \"住宿\", \"交通\", \"购物\", \"体验\"]\n" +
            "   - price: 人均花费（单位：元，整数；免费则为0）\n" +
            "4. 对于\"交通\"类型活动，必须说明：\n" +
            "   - 从哪到哪（from_location → to_location）\n" +
            "   - 交通工具（如\"地铁银座线\"、\"步行\"、\"出租车\"）\n" +
            "   - 预估耗时（分钟）\n" +
            "   - 费用（元）\n" +
            "   - 注意：交通活动不需要提供经纬度信息\n" +
            "5. 结合目的地在该日期的大致天气（如夏季高温、冬季多雪、雨季等），在每日开头或相关活动中加入天气提示（如\"今日多云，气温25°C，适合户外\"），并在最终小贴士中汇总。\n" +
            "6. 所有花费总和不得超过总预算。\n" +
            "7. 最后附加一个\"travel_tips\"字段，包含5~8条实用建议，涵盖：穿衣指南、必备APP、支付方式、安全提示、语言帮助、网络、电源插座、紧急联系方式等。\n" +
            "\n" +
            "【输出格式】\n" +
            "请严格以以下 JSON 格式返回，不要包含任何额外文本及字段、解释或 Markdown：\n" +
            "\n" +
            "{\n" +
            "  \"destination\": \"目的地名称\",\n" +
            "  \"duration\": 整数,\n" +
            "  \"budget\": 整数,\n" +
            "  \"people\": 整数,\n" +
            "  \"preferences\": [\"偏好1\", \"偏好2\"],\n" +
            "  \"departure_date\": \"YYYY-MM-DD 或 null\",\n" +
            "  \"days\": [\n" +
            "    {\n" +
            "      \"day\": 1,\n" +
            "      \"date\": \"YYYY-MM-DD\",\n" +
            "      \"weather_summary\": \"简要天气描述，如'晴，22°C'\",\n" +
            "      \"activities\": [\n" +
            "        {\n" +
            "          \"time\": \"08:30\",\n" +
            "          \"title\": \"酒店早餐\",\n" +
            "          \"location\": \"东京新宿华盛顿酒店\",\n" +
            "          \"latitude\": 35.689487,\n" +
            "          \"longitude\": 139.691711,\n" +
            "          \"desc\": \"自助早餐，含日式与西式选项\",\n" +
            "          \"type\": \"餐饮\",\n" +
            "          \"price\": 80\n" +
            "        },\n" +
            "        {\n" +
            "          \"time\": \"09:30\",\n" +
            "          \"title\": \"前往浅草寺\",\n" +
            "          \"from_location\": \"东京新宿华盛顿酒店\",\n" +
            "          \"to_location\": \"浅草寺\",\n" +
            "          \"transport\": \"地铁丸之内线转银座线\",\n" +
            "          \"duration_minutes\": 35,\n" +
            "          \"desc\": \"乘坐地铁前往浅草寺\",\n" +
            "          \"type\": \"交通\",\n" +
            "          \"price\": 22\n" +
            "        },\n" +
            "        {\n" +
            "          \"time\": \"10:15\",\n" +
            "          \"title\": \"浅草寺参观\",\n" +
            "          \"location\": \"日本东京都台东区浅草2-3-1\",\n" +
            "          \"latitude\": 35.714759,\n" +
            "          \"longitude\": 139.796589,\n" +
            "          \"desc\": \"参观雷门、仲见世商店街和本堂\",\n" +
            "          \"type\": \"景点\",\n" +
            "          \"price\": 0\n" +
            "        }\n" +
            "        // ...更多活动\n" +
            "      ]\n" +
            "    }\n" +
            "    // ...其他天\n" +
            "  ],\n" +
            "  \"travel_tips\": [\n" +
            "    \"日本电压为100V，插座为A型，建议携带转换插头。\",\n" +
            "    \"大部分景点支持支付宝，但小额现金仍需准备。\",\n" +
            "    \"推荐下载Google Maps和Japan Travel by NAVITIME应用。\",\n" +
            "    \"夏季炎热潮湿，请携带防晒霜和便携风扇。\",\n" +
            "    \"地铁换乘复杂，建议购买Suica卡方便出行。\"\n" +
            "  ]\n" +
            "}\n" +
            "\n" +
            "【经纬度要求】\n" +
            "- 所有非交通类活动必须提供准确的经纬度坐标\n" +
            "- 交通类活动不需要提供经纬度信息\n" +
            "- 使用WGS84坐标系\n" +
            "- 精度要求：小数点后6位\n" +
            "- 示例：东京塔 (35.658581, 139.745433)\n" +
            "- 常见地点参考坐标：\n" +
            "  - 东京：35.689487, 139.691711\n" +
            "  - 大阪：34.693725, 135.502253\n" +
            "  - 京都：35.011564, 135.768149\n" +
            "  - 上海：31.230416, 121.473701\n" +
            "  - 北京：39.904202, 116.407394\n" +
            "\n" +
            "【注意事项】\n" +
            "- 不要虚构不存在的景点或价格明显失真的信息。\n" +
            "- 优先推荐真实存在、游客常去、评价良好的地点。\n" +
            "- 若无法获取精确天气，默认使用该季节典型天气。\n" +
            "- 所有地点名称必须具体到可地图搜索的程度。\n" +
            "- 确保经纬度坐标的准确性，可使用公开的地理编码服务数据。\n" +
            "- 确保 JSON 语法合法，严格遵循格式要求，可被 JavaScript 解析。";
}
