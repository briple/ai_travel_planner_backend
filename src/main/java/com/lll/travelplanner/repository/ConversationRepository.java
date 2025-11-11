package com.lll.travelplanner.repository;

import com.lll.travelplanner.entity.Conversation;
import com.lll.travelplanner.entity.PhoneVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    List<Conversation> findByUserIdOrderByTimestampDesc(Long userId);
}
