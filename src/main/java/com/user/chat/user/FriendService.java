package com.user.chat.user;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FriendService {

    private final FriendRepository friendRepository;

    @Transactional
    public void addFriend(Long userId, Long friendId) {
        if (friendRepository.existsByUserIdAndFriendId(userId, friendId)) {
            return;
        }
        FriendEntity friend = FriendEntity.builder()
                .userId(userId)
                .friendId(friendId)
                .status(FriendEntity.FriendStatus.ACCEPTED) // 簡化成直接加好友
                .build();
        friendRepository.save(friend);
    }

    public List<FriendEntity> listFriends(Long userId) {
        return friendRepository.findByUserIdAndStatus(userId, FriendEntity.FriendStatus.ACCEPTED);
    }
}
