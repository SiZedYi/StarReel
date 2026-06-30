CREATE DATABASE IF NOT EXISTS star_reel
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE star_reel;

-- ===========================
-- USERS
-- ===========================
CREATE TABLE users (
    id CHAR(36) PRIMARY KEY,

    email VARCHAR(255) NOT NULL UNIQUE,
    display_name VARCHAR(100),
    avatar_url VARCHAR(500),

    language ENUM('vi','en','zh') DEFAULT 'vi',

    status ENUM('ACTIVE','SUSPENDED') DEFAULT 'ACTIVE',

    is_deleted BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP NULL
);

-- ===========================
-- ADMINS
-- ===========================
CREATE TABLE admins (
    id CHAR(36) PRIMARY KEY,

    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,

    name VARCHAR(100),

    language ENUM('vi','zh') DEFAULT 'vi',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===========================
-- VIDEOS
-- ===========================
CREATE TABLE videos (

    id CHAR(36) PRIMARY KEY,

    user_id CHAR(36) NOT NULL,

    title VARCHAR(60) NOT NULL,

    description TEXT,

    storage_key VARCHAR(500),

    play_url VARCHAR(1000),

    cover_url VARCHAR(1000),

    duration INT NOT NULL COMMENT 'seconds',

    file_size BIGINT NOT NULL,

    format ENUM('MP4','MOV'),

    status ENUM(
        'PENDING',
        'APPROVED',
        'REJECTED',
        'TAKEN_DOWN',
        'DELETED'
    ) DEFAULT 'PENDING',

    score DOUBLE DEFAULT 0,

    view_count BIGINT DEFAULT 0,

    like_count BIGINT DEFAULT 0,

    report_count BIGINT DEFAULT 0,

    published_at TIMESTAMP NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    deleted_at TIMESTAMP NULL,

    CONSTRAINT fk_video_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE INDEX idx_video_status
ON videos(status);

CREATE INDEX idx_video_publish
ON videos(published_at);

CREATE INDEX idx_video_score
ON videos(score DESC);

-- ===========================
-- VIDEO REVIEW
-- ===========================
CREATE TABLE video_reviews (

    id CHAR(36) PRIMARY KEY,

    video_id CHAR(36) NOT NULL,

    reviewer_id CHAR(36) NOT NULL,

    status ENUM(
        'APPROVED',
        'REJECTED'
    ) NOT NULL,

    reject_reason_code VARCHAR(100),

    reject_reason TEXT,

    reviewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_review_video
        FOREIGN KEY(video_id)
        REFERENCES videos(id),

    CONSTRAINT fk_review_admin
        FOREIGN KEY(reviewer_id)
        REFERENCES admins(id)
);

CREATE INDEX idx_review_video
ON video_reviews(video_id);

-- ===========================
-- VIDEO LIKES
-- ===========================
CREATE TABLE video_likes (

    id CHAR(36) PRIMARY KEY,

    user_id CHAR(36) NOT NULL,

    video_id CHAR(36) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_like_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_like_video
        FOREIGN KEY(video_id)
        REFERENCES videos(id),

    UNIQUE(user_id, video_id)
);

-- ===========================
-- USER FOLLOW
-- ===========================
CREATE TABLE user_follows (

    id CHAR(36) PRIMARY KEY,

    follower_id CHAR(36) NOT NULL,

    following_id CHAR(36) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_follow_follower
        FOREIGN KEY(follower_id)
        REFERENCES users(id),

    CONSTRAINT fk_follow_following
        FOREIGN KEY(following_id)
        REFERENCES users(id),

    UNIQUE(follower_id, following_id)
);

-- ===========================
-- REPORT
-- ===========================
CREATE TABLE video_reports (

    id CHAR(36) PRIMARY KEY,

    video_id CHAR(36) NOT NULL,

    reporter_id CHAR(36) NOT NULL,

    reason TEXT NOT NULL,

    status ENUM(
        'PENDING',
        'KEEP',
        'TAKEN_DOWN'
    ) DEFAULT 'PENDING',

    handled_by CHAR(36),

    handled_reason TEXT,

    handled_at TIMESTAMP NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_report_video
        FOREIGN KEY(video_id)
        REFERENCES videos(id),

    CONSTRAINT fk_report_user
        FOREIGN KEY(reporter_id)
        REFERENCES users(id),

    CONSTRAINT fk_report_admin
        FOREIGN KEY(handled_by)
        REFERENCES admins(id)
);

CREATE INDEX idx_report_status
ON video_reports(status);

-- ===========================
-- NOTIFICATION
-- ===========================
CREATE TABLE notifications (

    id CHAR(36) PRIMARY KEY,

    user_id CHAR(36) NOT NULL,

    type ENUM(
        'VIDEO_APPROVED',
        'VIDEO_REJECTED',
        'VIDEO_TAKEN_DOWN',
        'SYSTEM'
    ),

    title VARCHAR(255),

    content TEXT,

    reference_type ENUM(
        'VIDEO',
        'REPORT',
        'SYSTEM'
    ),

    reference_id CHAR(36),

    is_read BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_notification_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
);

CREATE INDEX idx_notification_user
ON notifications(user_id);

-- ===========================
-- EMAIL OTP
-- ===========================
CREATE TABLE email_otps (

    id CHAR(36) PRIMARY KEY,

    email VARCHAR(255) NOT NULL,

    code VARCHAR(10) NOT NULL,

    expired_at TIMESTAMP NOT NULL,

    used_at TIMESTAMP NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_email
ON email_otps(email);

-- ===========================
-- AUDIT LOG
-- ===========================
CREATE TABLE audit_logs (

    id CHAR(36) PRIMARY KEY,

    admin_id CHAR(36),

    action VARCHAR(100),

    entity VARCHAR(100),

    entity_id CHAR(36),

    old_value JSON,

    new_value JSON,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_audit_admin
        FOREIGN KEY(admin_id)
        REFERENCES admins(id)
);

-- ===========================
-- TRANSLATION
-- ===========================
CREATE TABLE translations (

    id CHAR(36) PRIMARY KEY,

    translation_key VARCHAR(100) UNIQUE,

    vi TEXT,

    en TEXT,

    zh TEXT
);

# INSERT MOCK USER
INSERT INTO users (
    id,
    email,
    display_name,
    avatar_url,
    language,
    status,
    is_deleted
)
VALUES (
           '1',
           'test@starreel.com',
           'Test User',
           NULL,
           'vi',
           'ACTIVE',
           0
       );