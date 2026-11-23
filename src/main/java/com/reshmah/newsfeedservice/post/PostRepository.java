// post/PostRepository.java
package com.reshmah.newsfeedservice.post;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}