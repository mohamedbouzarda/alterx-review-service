CREATE TABLE reviews (
    id                       UUID PRIMARY KEY,
    change_id                UUID NOT NULL UNIQUE,
    outsourcing_manager_id   VARCHAR(255),
    decision                 VARCHAR(20) NOT NULL,
    justification_text       TEXT,
    created_at                TIMESTAMP NOT NULL,
    decided_at                TIMESTAMP
);

CREATE INDEX idx_reviews_change_id ON reviews (change_id);