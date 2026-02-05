CREATE TABLE IF NOT EXISTS cve_records (
    id VARCHAR(50) PRIMARY KEY,
    description TEXT,
    base_score DOUBLE PRECISION,
    severity VARCHAR(20)
);
