CREATE TABLE IF NOT EXISTS movies_videos (
                                             id BIGSERIAL PRIMARY KEY,
                                             movie_id BIGINT REFERENCES movies(id),
    video_id BIGINT REFERENCES videos(id)
    );