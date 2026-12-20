CREATE TABLE claim (
    id BIGSERIAL PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES organisation(id),
    branch_id BIGINT NOT NULL REFERENCES branch(id),
    claim_number VARCHAR(100) NOT NULL,
    member_name VARCHAR(255) NOT NULL,
    insurer_name VARCHAR(255),
    claim_amount NUMERIC(12,2) NOT NULL DEFAULT 0,
    status VARCHAR(50) NOT NULL DEFAULT 'SUBMITTED',
    submitted_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (company_id, claim_number)
);
