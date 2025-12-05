package com.user.chat.presence;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/presence")
@RequiredArgsConstructor
public class PresenceController {

    private final PresenceService presenceService;

    /**
     * 前端心跳：用 POST /api/presence/ping?userId=1
     */
    @PostMapping("/ping")
    public void ping(@RequestParam Long userId) {
        presenceService.touchOnline(userId);
    }

    /**
     * 查某 user 是否在線（測試用 / 之後 API 用）
     */
    @GetMapping("/isOnline")
    public boolean isOnline(@RequestParam Long userId) {
        return presenceService.isOnline(userId);
    }
}
