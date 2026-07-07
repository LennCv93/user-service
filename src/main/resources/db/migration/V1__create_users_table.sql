CREATE TABLE users
(
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP(6) without TIME ZONE DEFAULT now(),
    updated_at TIMESTAMP(6) without TIME ZONE DEFAULT now()
);