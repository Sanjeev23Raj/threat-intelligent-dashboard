# Database Schema

## Tables

### cve_records
- `id` (VARCHAR): CVE ID (e.g., CVE-2024-1234)
- `description` (TEXT)
- `published_date` (TIMESTAMP)
- `last_modified_date` (TIMESTAMP)
- `base_score` (FLOAT)
- `risk_score` (FLOAT): Calculated by Risk Engine
- `severity` (VARCHAR): LOW, MEDIUM, HIGH, CRITICAL

### ingestion_logs
- `id` (BIGINT)
- `timestamp` (TIMESTAMP)
- `records_processed` (INT)
- `status` (VARCHAR)
