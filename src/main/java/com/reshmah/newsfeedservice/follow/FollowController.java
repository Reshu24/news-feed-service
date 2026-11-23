// follow/FollowController.java
package com.reshmah.newsfeedservice.follow;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{followerId}/following/{followeeId}")
@RequiredArgsConstructor
public class FollowController {

    private final FollowService followService;

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void follow(@PathVariable Long followerId, @PathVariable Long followeeId) {
        followService.follow(followerId, followeeId);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unfollow(@PathVariable Long followerId, @PathVariable Long followeeId) {
        followService.unfollow(followerId, followeeId);
    }
}