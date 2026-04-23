CREATE TABLE offers (
    id             BIGSERIAL     PRIMARY KEY,
    title          VARCHAR(255)  NOT NULL,
    description    TEXT,
    affiliate_link VARCHAR(2048) NOT NULL,
    created_at     TIMESTAMPTZ   NOT NULL DEFAULT now()
);
