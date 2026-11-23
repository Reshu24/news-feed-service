// feed/FanOutService.java
package com.reshmah.newsfeedservice.feed;

import com.reshmah.newsfeedservice.follow.FollowRepository;
import com.reshmah.newsfeedservice.post.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Limit;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FanOutService {

    private static final int BATCH_SIZE = 500;

    private final FollowRepository followRepository;
    private final TimelineStore timelineStore;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onPostCreated(PostCreatedEvent event) {
        try {
            long lastFollowerId = 0;
            int total = 0;

            while (true) {
                List<Long> batch = followRepository.findFollowerIds(
                        event.authorId(), lastFollowerId, Limit.of(BATCH_SIZE));
                if (batch.isEmpty()) {
                    break;
                }
                timelineStore.addToTimelines(batch, event.postId());
                total += batch.size();
                lastFollowerId = batch.get(batch.size() - 1);
            }

            log.info("Fanned out post {} to {} followers", event.postId(), total);
        } catch (Exception e) {
            // Runs on a background thread: nobody is waiting, so log it, don't throw.
            log.error("Fan-out failed for post {}", event.postId(), e);
        }
    }
}