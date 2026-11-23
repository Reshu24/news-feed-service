// follow/FollowService.java
package com.reshmah.newsfeedservice.follow;

import com.reshmah.newsfeedservice.common.ApiException;
import com.reshmah.newsfeedservice.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FollowService {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;

    @Transactional
    public void follow(Long followerId, Long followeeId) {
        if (followerId.equals(followeeId)) {
            throw ApiException.badRequest("Users cannot follow themselves");
        }
        requireUser(followerId);
        requireUser(followeeId);

        if (followRepository.insertIfAbsent(followerId, followeeId) == 1) {
            userRepository.incrementFollowerCount(followeeId);
        }
    }

    @Transactional
    public void unfollow(Long followerId, Long followeeId) {
        requireUser(followerId);
        requireUser(followeeId);

        if (followRepository.deleteFollow(followerId, followeeId) == 1) {
            userRepository.decrementFollowerCount(followeeId);
        }
    }

    private void requireUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw ApiException.notFound("User not found: " + id);
        }
    }
}