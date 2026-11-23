package com.reshmah.newsfeedservice.post;

import java.time.Instant;

public record PostResponse(Long id, Long authorId, String content, Instant createdAt) {

    public static PostResponse from(Post p) {
        return new PostResponse(p.getId(), p.getAuthorId(), p.getContent(), p.getCreatedAt());
    }
}