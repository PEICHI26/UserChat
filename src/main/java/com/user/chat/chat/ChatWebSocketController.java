package com.user.chat.chat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.user.chat.presence.PresenceService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;
    private final PresenceService presenceService;
    /**
     * Client 送到 /app/chat.send
     */
    @MessageMapping("/chat.send")
    public void send(ChatMessageRequest request){
        ChatMessage saved = chatService.sendMessage(
                request.getFromUserId(),
                request.getToUserId(),
                request.getContent()
        );

        // 推給接收者（私訊 queue）
        Long toUserId = saved.getToUserId();
        boolean online = presenceService.isOnline(toUserId);

        if (online) {
            String destination = "/queue/chat." + toUserId;
            messagingTemplate.convertAndSend(destination, saved);
        } else {
            // 對方不在線：目前先單純存 MongoDB（已經在 ChatService 做了）
            // 之後你可以在這裡串推播 / 未讀提醒等
            System.out.println("User " + toUserId + " is offline, skip WS push");
        }

    }

}
