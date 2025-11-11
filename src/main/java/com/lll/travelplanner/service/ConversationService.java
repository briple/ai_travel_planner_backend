package com.lll.travelplanner.service;

import com.lll.travelplanner.entity.ChatMessage;
import com.lll.travelplanner.entity.Conversation;

import java.util.List;

public interface ConversationService {
    Long createConversation(Long userId);

    List<Conversation> getConversationsByUserId(Long userId);

    List<ChatMessage> getMessagesByConversationId(Long conversationId);

    ChatMessage saveMessage(Long conversationId, String role, String message, Long planId);

    void updateConversationTitle(Long conversationId, String title);
}
