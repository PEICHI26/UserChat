package com.user.chat.chat;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMessageRepository messageRepository;

    public ChatMessage sendMessage(Long fromUserId, Long toUserId, String content) {
        String conversationId = buildConversationId(fromUserId, toUserId);

        ChatMessage message = ChatMessage.builder()
                .conversationId(conversationId)
                .fromUserId(fromUserId)
                .toUserId(toUserId)
                .content(content)
                .createdAt(Instant.now())
                .status(ChatMessage.MessageStatus.SENT)
                .build();

        return messageRepository.save(message);
    }

    public List<ChatMessage> getMessages(Long user1Id, Long user2Id) {
        String conversationId = buildConversationId(user1Id, user2Id);
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
    }

    private String buildConversationId(Long user1Id, Long user2Id) {
        // small-big 固定順序，確保雙向對話用同一 conversationId
        if (user1Id < user2Id) {
            return user1Id + "_" + user2Id;
        } else {
            return user2Id + "_" + user1Id;
        }
    }

}
