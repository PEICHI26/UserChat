package com.user.chat.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FriendRepository extends JpaRepository<FriendEntity, Long> {

    List<FriendEntity> findByUserIdAndStatus(Long userId, FriendEntity.FriendStatus status);

    boolean existsByUserIdAndFriendId(Long userId, Long friendId);
}
