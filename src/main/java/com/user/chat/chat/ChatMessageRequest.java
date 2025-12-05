package com.user.chat.chat;

import lombok.Data;

@Data
public class ChatMessageRequest {
    private Long fromUserId;
    private Long toUserId;
    private String content;
}
