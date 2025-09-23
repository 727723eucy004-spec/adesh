-- This file ensures the table exists for tests
CREATE TABLE IF NOT EXISTS shows (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    genre VARCHAR(255),
    release_year INTEGER,
    rating INTEGER,
    duration INTEGER
);