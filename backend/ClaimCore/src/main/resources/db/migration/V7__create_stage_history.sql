CREATE TABLE stage_history (
    id BIGSERIAL PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES organisation(id),
    claim_id BIGINT NOT NULL REFERENCES claim(id),
    stage VARCHAR(100) NOT NULL,
    changed_by_user_id BIGINT REFERENCES app_user(id),
    remarks TEXT,
    changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
