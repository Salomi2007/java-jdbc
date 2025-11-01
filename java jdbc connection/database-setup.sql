-- Create database
CREATE DATABASE quizdb;

-- Connect to the database and create tables (Spring Boot will auto-create these)
-- But you can run this if needed:

-- CREATE TABLE question (
--     id BIGSERIAL PRIMARY KEY,
--     question_text VARCHAR(500) NOT NULL,
--     correct_answer VARCHAR(200) NOT NULL,
--     category VARCHAR(50) NOT NULL
-- );

-- CREATE TABLE question_options (
--     question_id BIGINT REFERENCES question(id),
--     options VARCHAR(200)
-- );

-- CREATE TABLE player (
--     id BIGSERIAL PRIMARY KEY,
--     name VARCHAR(100) NOT NULL,
--     score INTEGER DEFAULT 0,
--     session_id VARCHAR(100) UNIQUE
-- );