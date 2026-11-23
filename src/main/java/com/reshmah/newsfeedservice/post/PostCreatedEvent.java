// post/PostCreatedEvent.java
package com.reshmah.newsfeedservice.post;

public record PostCreatedEvent(Long postId, Long authorId) {}