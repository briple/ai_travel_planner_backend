package com.lll.travelplanner.controller;


import com.lll.travelplanner.entity.ChatMessage;
import com.lll.travelplanner.entity.Conversation;
import com.lll.travelplanner.service.ConversationService;
import com.lll.travelplanner.util.MyResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversation")
public class ConversationController {

    @Autowired
    ConversationService conversationService;

    /**
     * 创建新对话
     */
    @PostMapping
    public MyResponse createConversation(@RequestParam Long userId) {
        Long conversationId = conversationService.createConversation(userId);
        return MyResponse.success("创建对话成功", conversationId);
    }
    /**
     * 根据 conversationId 获取该对话的所有消息
     */
    @GetMapping("/{conversationId}/messages")
    public MyResponse getMessagesByConversationId(@PathVariable Long conversationId) {
        List<ChatMessage> messages = conversationService.getMessagesByConversationId(conversationId);
        return MyResponse.success("获取消息成功", messages);
    }

    /**
     * 根据 userId 获取该用户的所有对话
     */
    @GetMapping("/user/{userId}")
    public MyResponse getConversationsByUserId(@PathVariable Long userId) {
        List<Conversation> conversations = conversationService.getConversationsByUserId(userId);
        return MyResponse.success("获取对话列表成功", conversations);
    }
}
