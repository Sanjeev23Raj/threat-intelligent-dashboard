# Threat Intelligent Dashboard

A comprehensive dashboard for monitoring, scoring, and analyzing Cve (Common Vulnerabilities and Exposures) risks in real-time.

## Project Structure

- **backend/**: Spring Boot multi-module application.
    - `shared-core`: Common utilities and domain objects.
    - `ingestion-service`: Fetches CVE data from NVD.
    - `risk-engine`: Calculates risk scores.
    - `analytics-service`: Provides stats and query capabilities.
    - `gateway`: API Gateway for routing.
- **frontend/**: React + Vite Single Page Application.
- **docker/**: Containerization configuration.
- **docs/**: Project documentation.

## Getting Started

See `docs/` for detailed architecture and setup guides.
