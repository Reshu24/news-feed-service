package com.reshmah.newsfeedservice.follow;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Limit;

import java.util.List;

public interface FollowRepository extends JpaRepository<Follow, FollowId> {

    /** Returns 1 if a new row was inserted, 0 if the follow already existed. */
    @Modifying
    @Query(value = """
            INSERT INTO follows (follower_id, followee_id)
            VALUES (:followerId, :followeeId)
            ON CONFLICT DO NOTHING
            """, nativeQuery = true)
    int insertIfAbsent(@Param("followerId") Long followerId,
                       @Param("followeeId") Long followeeId);

    /** Returns 1 if a follow was removed, 0 if there was nothing to remove. */
    @Modifying
    @Query("DELETE FROM Follow f WHERE f.id.followerId = :followerId " +
            "AND f.id.followeeId = :followeeId")
    int deleteFollow(@Param("followerId") Long followerId,
                     @Param("followeeId") Long followeeId);

    @Query("""
        SELECT f.id.followerId FROM Follow f
        WHERE f.id.followeeId = :followeeId AND f.id.followerId > :afterFollowerId
        ORDER BY f.id.followerId
        """)
    List<Long> findFollowerIds(@Param("followeeId") Long followeeId,
                               @Param("afterFollowerId") Long afterFollowerId,
                               Limit limit);
}