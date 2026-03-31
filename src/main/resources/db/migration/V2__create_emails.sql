CREATE TABLE emails (
    id BIGSERIAL PRIMARY KEY,                  -- идентификатор email
    email VARCHAR(255) NOT NULL UNIQUE,        -- email (уникальный)
    user_id BIGINT NOT NULL,                   -- ссылка на пользователя

    CONSTRAINT fk_emails_user
        FOREIGN KEY (user_id)
            REFERENCES users(id)
            ON DELETE CASCADE
);