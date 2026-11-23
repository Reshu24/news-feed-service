package com.reshmah.newsfeedservice.post;

import com.reshmah.newsfeedservice.common.ApiException;
import com.reshmah.newsfeedservice.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.ApplicationEventPublisher;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final ApplicationEventPublisher events;

    @Transactional
    public PostResponse create(CreatePostRequest request) {
        if (!userRepository.existsById(request.authorId())) {
            throw ApiException.notFound("User not found: " + request.authorId());
        }
        Post saved = postRepository.save(new Post(request.authorId(), request.content()));
        events.publishEvent(new PostCreatedEvent(saved.getId(), saved.getAuthorId()));
        return PostResponse.from(saved);
    }
}