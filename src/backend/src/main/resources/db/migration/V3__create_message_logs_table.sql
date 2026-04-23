CREATE TABLE message_logs (
    id       BIGSERIAL    PRIMARY KEY,
    user_id  BIGINT       NOT NULL REFERENCES users(id),
    offer_id BIGINT       NOT NULL REFERENCES offers(id),
    sent_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    status   VARCHAR(10)  NOT NULL CHECK (status IN ('SENT', 'FAILED'))
);
