CREATE TABLE users (
    id               BIGSERIAL    PRIMARY KEY,
    telegram_user_id BIGINT       NOT NULL UNIQUE,
    telegram_chat_id BIGINT       NOT NULL,
    active           BOOLEAN      NOT NULL DEFAULT TRUE,
    consent_given    BOOLEAN      NOT NULL DEFAULT FALSE,
    consent_at       TIMESTAMPTZ,
    created_at       TIMESTAMPTZ  NOT NULL DEFAULT now()
);
