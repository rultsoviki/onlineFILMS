CREATE TABLE IF NOT EXISTS videos (
                                      id BIGSERIAL PRIMARY KEY,
                                      video_id VARCHAR(255),
    video_key VARCHAR(50) NOT NULL,
    name VARCHAR(500) NOT NULL,
    site VARCHAR(50),
    type VARCHAR(50),
    size INTEGER,
    url VARCHAR(255)
    );