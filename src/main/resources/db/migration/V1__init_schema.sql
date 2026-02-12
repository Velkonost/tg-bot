CREATE TABLE users (
    id          BIGSERIAL PRIMARY KEY,
    telegram_id BIGINT       NOT NULL UNIQUE,
    timezone    VARCHAR(64)  NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE reminders (
    id            BIGSERIAL    PRIMARY KEY,
    user_id       BIGINT       NOT NULL REFERENCES users(id),
    text          TEXT         NOT NULL,
    next_run_utc  TIMESTAMPTZ  NOT NULL,
    recurrence    VARCHAR(32),          -- NULL = one-time, DAILY, WEEKLY, etc.
    status        VARCHAR(16)  NOT NULL DEFAULT 'ACTIVE',  -- ACTIVE, COMPLETED
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_reminders_next_run ON reminders (next_run_utc) WHERE status = 'ACTIVE';
CREATE INDEX idx_reminders_user     ON reminders (user_id);

CREATE TABLE deliveries (
    id            BIGSERIAL    PRIMARY KEY,
    reminder_id   BIGINT       NOT NULL REFERENCES reminders(id) ON DELETE CASCADE,
    delivered_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    success       BOOLEAN      NOT NULL
);

CREATE INDEX idx_deliveries_reminder ON deliveries (reminder_id);
CREATE INDEX idx_deliveries_date     ON deliveries (delivered_at);
