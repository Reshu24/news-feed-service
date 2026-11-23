CREATE TABLE users (
                       id             BIGSERIAL    PRIMARY KEY,
                       username       VARCHAR(50)  NOT NULL UNIQUE,
                       display_name   VARCHAR(100) NOT NULL,
                       follower_count BIGINT       NOT NULL DEFAULT 0,
                       created_at     TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE follows (
                         follower_id BIGINT      NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                         followee_id BIGINT      NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                         created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
                         PRIMARY KEY (follower_id, followee_id),
                         CHECK (follower_id <> followee_id)
);

-- "Who follows X?" is the query fan-out-on-write runs on every post.
CREATE INDEX idx_follows_followee ON follows (followee_id);

CREATE TABLE posts (
                       id         BIGSERIAL   PRIMARY KEY,
                       author_id  BIGINT      NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                       content    VARCHAR(500) NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- "Latest posts by author X": used later for the hybrid read-time merge.
CREATE INDEX idx_posts_author_created ON posts (author_id, created_at DESC, id DESC);