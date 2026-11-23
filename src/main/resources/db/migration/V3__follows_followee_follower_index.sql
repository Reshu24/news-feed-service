CREATE INDEX idx_follows_followee_follower ON follows (followee_id, follower_id);
DROP INDEX idx_follows_followee;