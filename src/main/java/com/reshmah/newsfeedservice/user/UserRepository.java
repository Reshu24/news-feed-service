// user/UserRepository.java
package com.reshmah.newsfeedservice.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);

    @Modifying
    @Query("UPDATE User u SET u.followerCount = u.followerCount + 1 WHERE u.id = :id")
    int incrementFollowerCount(@Param("id") Long id);

    @Modifying
    @Query("UPDATE User u SET u.followerCount = u.followerCount - 1 " +
            "WHERE u.id = :id AND u.followerCount > 0")
    int decrementFollowerCount(@Param("id") Long id);
}