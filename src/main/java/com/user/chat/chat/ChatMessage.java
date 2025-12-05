package com.user.chat.chat;

import java.time.Instant;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Document(collection = "messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {
    @Id
    private String id;

    private String conversationId; // ex: user1Id_user2Id(排序後)

    private Long fromUserId;
    private Long toUserId;

    private String content;

    //用來做 TTL 的欄位 TTL index 會由 Spring Data MongoDB 自動建立一次，之後 MongoDB 會自動在 createdAt+6 個月後刪掉文件。
    @Indexed(expireAfter = "15552000s") // 180 天 = 6 個月
    private Instant createdAt;

    private MessageStatus status;

    public enum MessageStatus {
        SENT, DELIVERED, READ
    }
}
