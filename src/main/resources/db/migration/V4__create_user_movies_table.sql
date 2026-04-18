CREATE TABLE IF NOT EXISTS user_movies (
                                           id BIGSERIAL PRIMARY KEY,
                                           user_id BIGINT REFERENCES users(id),
    movie_id BIGINT REFERENCES movies(id),
    user_rating FLOAT,
    status VARCHAR(20),
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );