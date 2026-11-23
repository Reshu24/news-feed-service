// user/UserResponse.java
package com.reshmah.newsfeedservice.user;

import java.time.Instant;

public record UserResponse(Long id, String username, String displayName,
                           long followerCount, Instant createdAt) {

    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getUsername(), u.getDisplayName(),
                u.getFollowerCount(), u.getCreatedAt());
    }
}