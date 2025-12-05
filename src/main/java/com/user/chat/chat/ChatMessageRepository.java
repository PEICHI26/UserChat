package com.user.chat.chat;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.user.chat.chat.ChatMessage;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {

    List<ChatMessage> findByConversationIdOrderByCreatedAtAsc(String conversationId);
}
