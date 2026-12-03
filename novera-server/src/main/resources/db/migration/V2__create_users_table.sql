CREATE TABLE users
(
   id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
   username   VARCHAR(50)  NOT NULL UNIQUE,
   password   VARCHAR(255) NOT NULL,
   role       VARCHAR(20)  NOT NULL DEFAULT 'ADMIN',
   created_at TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);
-- Remove any data if present in Users Table
TRUNCATE TABLE users;

-- Seed admin user (password is BCrypt hash for 'admin123')
INSERT INTO users (username, password, role)
VALUES ('admin', '$2a$12$kOYjsB8vFVYpNieKL3zrt.W/MAAoHIYD2T7yXP789xYLLFsoNhOge', 'ADMIN');