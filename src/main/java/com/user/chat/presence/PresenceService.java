package com.user.chat.presence;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PresenceService {

    private final StringRedisTemplate redisTemplate;

    private static final String KEY_PREFIX = "presence:user:";
    // 在線 TTL，這裡先設 90 秒，你可以自己調整
    private static final Duration PRESENCE_TTL = Duration.ofSeconds(90);

    /**
     * 更新使用者在線狀態（心跳）
     */
    public void touchOnline(Long userId) {
        String key = KEY_PREFIX + userId;
        // 寫一個簡單 value + TTL
        redisTemplate.opsForValue().set(key, "online", PRESENCE_TTL);
    }

    /**
     * 判斷 user 是否在線
     */
    public boolean isOnline(Long userId) {
        String key = KEY_PREFIX + userId;
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    /**
     * 主動標記離線（如果你之後在 disconnect event 要用）
     */
    public void setOffline(Long userId) {
        String key = KEY_PREFIX + userId;
        redisTemplate.delete(key);
    }

}
