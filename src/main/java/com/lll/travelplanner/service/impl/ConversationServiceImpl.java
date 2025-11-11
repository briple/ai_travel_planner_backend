package com.lll.travelplanner.service.impl;

import com.lll.travelplanner.entity.ChatMessage;
import com.lll.travelplanner.entity.Conversation;
import com.lll.travelplanner.repository.ChatMessageRepository;
import com.lll.travelplanner.repository.ConversationRepository;
import com.lll.travelplanner.service.ConversationService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConversationServiceImpl implements ConversationService {

    @Autowired
    ConversationRepository conversationRepository;

    @Autowired
    ChatMessageRepository chatMessageRepository;




    @Override
    public Long createConversation(Long userId) {
        Conversation conversation = new Conversation();
        conversation.setUserId(userId);
        return conversationRepository.save(conversation).getConversationId();
    }

    @Override
    public List<Conversation> getConversationsByUserId(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return conversationRepository.findByUserIdOrderByTimestampDesc(userId);
    }

    @Override
    public List<ChatMessage> getMessagesByConversationId(Long conversationId) {
        if (conversationId == null) {
            return List.of();
        }
        return chatMessageRepository.findByConversationIdOrderByTimestampAsc(conversationId);
    }

    @Override
    @Transactional
    public ChatMessage saveMessage(Long conversationId, String role, String message,Long planId) {
        boolean exists = conversationRepository.existsById(conversationId);
        if (!exists) {
            throw new IllegalArgumentException("对话不存在，conversationId: " + conversationId);
        }
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setConversationId(conversationId);
        chatMessage.setRole(role.trim());
        if(role.equals("assistant")){
            chatMessage.setPlanId(planId);
        } else{
            chatMessage.setMessage(message);
        }
        return chatMessageRepository.save(chatMessage);
    }

    @Override
    @Transactional
    public void updateConversationTitle(Long conversationId, String title) {

        Optional<Conversation> conversationOpt = conversationRepository.findById(conversationId);
        if (conversationOpt.isPresent()) {
            Conversation conversation = conversationOpt.get();
            conversation.setTitle(title);
            conversationRepository.save(conversation);
        } else {
            throw new IllegalArgumentException("对话不存在，conversationId: " + conversationId);
        }
    }


}
