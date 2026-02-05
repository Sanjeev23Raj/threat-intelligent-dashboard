# API Contract

## Ingestion Service
- `POST /api/ingest/trigger`: Manual trigger for NVD fetch.
- `GET /api/ingest/status`: Current status of ingestion jobs.

## Risk Engine
- `POST /api/risk/score`: Calculate score for a specific CVE payload (dry run).

## Analytics Service
- `GET /api/stats/summary`: Global stats (total CVEs, high risk count).
- `GET /api/stats/trends`: Trend data for charts.
- `GET /api/cves`: Searchable, paginated CVE list.
