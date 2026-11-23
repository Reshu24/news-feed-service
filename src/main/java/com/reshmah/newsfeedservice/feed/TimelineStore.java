// feed/TimelineStore.java
package com.reshmah.newsfeedservice.feed;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TimelineStore {

    /** Each user's timeline keeps only their newest N posts. */
    public static final int MAX_TIMELINE_SIZE = 500;

    private final StringRedisTemplate redis;

    public static String key(Long userId) {
        return "feed:" + userId;
    }

    /** Push one post ID into many users' timelines in a single network round trip. */
    public void addToTimelines(List<Long> userIds, long postId) {
        var serializer = redis.getStringSerializer();
        byte[] member = serializer.serialize(String.valueOf(postId));

        redis.executePipelined((RedisCallback<Object>) connection -> {
            for (Long userId : userIds) {
                byte[] key = serializer.serialize(key(userId));
                connection.zSetCommands().zAdd(key, postId, member);
                // Keep only the newest MAX entries: drop ranks 0 .. -(MAX+1).
                connection.zSetCommands().zRemRange(key, 0, -(MAX_TIMELINE_SIZE + 1));
            }
            return null;
        });
    }
}